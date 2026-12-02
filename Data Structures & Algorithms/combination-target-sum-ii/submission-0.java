class Solution {
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
    List<List<Integer>> result = new ArrayList<>();

        // Sort to handle duplicates and enable pruning
        Arrays.sort(candidates);

        backtrack(candidates, target, 0,
                  new ArrayList<>(), result);

        return result;
    }

    private static void backtrack(
            int[] candidates,
            int remaining,
            int start,
            List<Integer> current,
            List<List<Integer>> result) {

        // Target achieved
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {

            // Skip duplicate elements at the same level
            if (i > start &&
                candidates[i] == candidates[i - 1]) {
                continue;
            }

            // Since array is sorted, no need to continue
            if (candidates[i] > remaining) {
                break;
            }

            // Choose
            current.add(candidates[i]);

            // Move to i + 1 because each element
            // can be used only once
            backtrack(
                candidates,
                remaining - candidates[i],
                i + 1,
                current,
                result
            );

            // Undo choice (Backtracking)
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {

        int[] candidates = {9, 2, 2, 4, 6, 1, 5};
        int target = 8;

        List<List<Integer>> result =
                combinationSum2(candidates, target);

        System.out.println(result);
    }
}
