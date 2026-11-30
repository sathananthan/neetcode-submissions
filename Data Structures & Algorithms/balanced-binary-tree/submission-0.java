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
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    private static int height(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        // Find left subtree height
        int leftHeight = height(root.left);

        // If left subtree is unbalanced, stop
        if (leftHeight == -1) {
            return -1;
        }

        // Find right subtree height
        int rightHeight = height(root.right);

        // If right subtree is unbalanced, stop
        if (rightHeight == -1) {
            return -1;
        }

        // Check height difference
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        // Return height if balanced
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
