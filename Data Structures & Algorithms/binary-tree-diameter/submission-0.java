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
 // Stores the maximum diameter found
    static int diameter = 0;

class Solution {
    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;

        calculateHeight(root);

        return diameter;
    }

    public static int calculateHeight(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        // Find left subtree height
        int leftHeight = calculateHeight(root.left);

        // Find right subtree height
        int rightHeight = calculateHeight(root.right);

        // Calculate diameter passing through current node
        int currentDiameter = leftHeight + rightHeight;

        // Update maximum diameter
        diameter = Math.max(diameter, currentDiameter);

        // Return height of current subtree
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
