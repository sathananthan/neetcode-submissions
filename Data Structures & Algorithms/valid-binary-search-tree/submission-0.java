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
    public boolean isValidBST(TreeNode root) {
          return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(TreeNode node, long min, long max) {

        // Empty node is valid
        if (node == null) {
            return true;
        }

        // Check whether current value is within range
        if (node.val <= min || node.val >= max) {
            return false;
        }

        // Validate left and right subtrees
        return validate(node.left, min, node.val)
            && validate(node.right, node.val, max);
    }
}
