class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();

        backtrack(s, 0, new ArrayList<>(), result);

        return result;
    }

    private static void backtrack(
            String s,
            int start,
            List<String> current,
            List<List<String>> result) {

        // Entire string has been partitioned
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try every possible ending position
        for (int end = start; end < s.length(); end++) {

            // Check whether substring is a palindrome
            if (isPalindrome(s, start, end)) {

                // Choose
                String substring = s.substring(start, end + 1);
                current.add(substring);

                // Explore remaining string
                backtrack(s, end + 1, current, result);

                // Backtrack
                current.remove(current.size() - 1);
            }
        }
    }

    private static boolean isPalindrome(
            String s, int left, int right) {

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
