class Solution {
    
    static String[] phone = {
        "",     // 0
        "",     // 1
        "abc",  // 2
        "def",  // 3
        "ghi",  // 4
        "jkl",  // 5
        "mno",  // 6
        "pqrs", // 7
        "tuv",  // 8
        "wxyz"  // 9
    };

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();

        // Empty input means no combinations
        if (digits == null || digits.isEmpty()) {
            return result;
        }

        backtrack(digits, 0, new StringBuilder(), result);

        return result;
    }

    static void backtrack(
        String digits,
        int index,
        StringBuilder current,
        List<String> result
    ) {

        // Base case: all digits have been processed
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        // Get letters mapped to the current digit
        String letters = phone[digits.charAt(index) - '0'];

        // Try every possible letter
        for (int i = 0; i < letters.length(); i++) {

            // Choose
            current.append(letters.charAt(i));

            // Explore next digit
            backtrack(digits, index + 1, current, result);

            // Undo (backtrack)
            current.deleteCharAt(current.length() - 1);
        }
    }
}
