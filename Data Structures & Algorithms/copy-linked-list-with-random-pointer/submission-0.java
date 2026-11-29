/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        // Step 1: Create a HashMap
        // Original node -> Copied node
        HashMap<Node, Node> map = new HashMap<>();

        // Pass 1: Create all copied nodes
        Node curr = head;

        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        // Pass 2: Connect next and random pointers
        curr = head;

        while (curr != null) {

            Node copy = map.get(curr);

            // Connect copied next pointer
            copy.next = map.get(curr.next);

            // Connect copied random pointer
            copy.random = map.get(curr.random);

            curr = curr.next;
        }

        // Return copied head
        return map.get(head);
    }
}
