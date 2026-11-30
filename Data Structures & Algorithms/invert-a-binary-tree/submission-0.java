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
    public TreeNode invertTree(TreeNode root) {
        // Base case: empty tree
        if (root == null) {
            return null;
        }

        // Step 1: Swap left and right children
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // Step 2: Invert left subtree
        invertTree(root.left);

        // Step 3: Invert right subtree
        invertTree(root.right);

        return root;
    }
}
