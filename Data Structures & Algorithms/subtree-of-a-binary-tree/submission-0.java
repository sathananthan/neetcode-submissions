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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        // An empty tree is considered a subtree
        if (subRoot == null) {
            return true;
        }

        // Main tree is empty, but subRoot is not
        if (root == null) {
            return false;
        }

        // Check whether the trees match at the current node
        if (isSameTree(root, subRoot)) {
            return true;
        }

        // Search in the left or right subtree
        return isSubtree(root.left, subRoot)
                || isSubtree(root.right, subRoot);
    }

    // Compare two trees exactly (Same Binary Tree)
    public static boolean isSameTree(TreeNode p, TreeNode q) {

        // Both nodes are empty
        if (p == null && q == null) {
            return true;
        }

        // Only one node is empty
        if (p == null || q == null) {
            return false;
        }

        // Node values are different
        if (p.val != q.val) {
            return false;
        }

        // Compare both left and right subtrees
        return isSameTree(p.left, q.left)
                && isSameTree(p.right, q.right);
    }
}
