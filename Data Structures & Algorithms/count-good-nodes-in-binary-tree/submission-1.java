/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public static int goodNodes(TreeNode root) {
    return dfs(root, Integer.MIN_VALUE);
}

public static int dfs(TreeNode root, int maxValue) {

    if (root == null) {
        return 0;
    }

    int count = 0;

    if (root.val >= maxValue) {
        count = 1;
    }

    int newMax = Math.max(maxValue, root.val);

    count += dfs(root.left, newMax);
    count += dfs(root.right, newMax);

    return count;
}
}
