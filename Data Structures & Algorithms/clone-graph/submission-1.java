/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        HashMap<Node, Node> map = new HashMap<>();

        return dfs(node, map);
    }

    private Node dfs(Node node, HashMap<Node, Node> map) {

        // Empty graph
        if (node == null) {
            return null;
        }

        // Already copied this node
        if (map.containsKey(node)) {
            return map.get(node);
        }

        // Create a new copy
        Node copy = new Node(node.val);

        // Remember original -> copy BEFORE exploring neighbors
        map.put(node, copy);

        // Copy all neighbors
        for (Node neighbor : node.neighbors) {

            Node copiedNeighbor = dfs(neighbor, map);

            copy.neighbors.add(copiedNeighbor);
        }

        return copy;
    }
}