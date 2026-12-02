class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
    List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        backtrack(nums, target, 0, new ArrayList<>(), result);

        return result;
    }

    private static void backtrack(
            int[] nums,
            int remaining,
            int start,
            List<Integer> current,
            List<List<Integer>> result) {

        // Base case: target reached
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try all numbers from the current index
        for (int i = start; i < nums.length; i++) {

            // Since array is sorted, no need to continue
            if (nums[i] > remaining) {
                break;
            }

            // Choose
            current.add(nums[i]);

            // Explore
            // i instead of i + 1 allows reuse of same number
            backtrack(
                nums,
                remaining - nums[i],
                i,
                current,
                result
            );

            // Undo the choice
            current.remove(current.size() - 1);
        }
    }
}
