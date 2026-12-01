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
static int maxSum;

class Solution {
    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;

        maxGain(root);

        return maxSum;
    }

    private static int maxGain(TreeNode node) {

        // Base case
        if (node == null) {
            return 0;
        }

        // Find maximum gain from left and right subtrees
        int leftGain = maxGain(node.left);
        int rightGain = maxGain(node.right);

        // Ignore negative paths
        leftGain = Math.max(0, leftGain);
        rightGain = Math.max(0, rightGain);

        // Maximum path passing THROUGH this node
        int pathSum = node.val + leftGain + rightGain;

        // Update global answer
        maxSum = Math.max(maxSum, pathSum);

        // Return only ONE branch to parent
        return node.val + Math.max(leftGain, rightGain);
    }
}
