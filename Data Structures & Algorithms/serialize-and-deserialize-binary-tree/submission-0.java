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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
    StringBuilder result = new StringBuilder();

        preorder(root, result);

        return result.toString();
    }

    private void preorder(TreeNode node, StringBuilder result) {

        if (node == null) {
            result.append("null,");
            return;
        }

        // Save root
        result.append(node.val).append(",");

        // Save left subtree
        preorder(node.left, result);

        // Save right subtree
        preorder(node.right, result);
    }

    // DESERIALIZATION
    public TreeNode deserialize(String data) {

        String[] values = data.split(",");

        int[] index = {0};

        return buildTree(values, index);
    }

    private TreeNode buildTree(String[] values, int[] index) {

        String value = values[index[0]];
        index[0]++;

        if (value.equals("null")) {
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(value));

        root.left = buildTree(values, index);

        root.right = buildTree(values, index);

        return root;
    }
}
