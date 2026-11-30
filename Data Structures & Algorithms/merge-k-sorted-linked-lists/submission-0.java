/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        // Min Heap
        PriorityQueue<ListNode> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );

        // Add first ListNode of every non-empty list
        for (ListNode ListNode : lists) {
            if (ListNode != null) {
                pq.offer(ListNode);
            }
        }

        // Dummy ListNode
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        // Process until heap becomes empty
        while (!pq.isEmpty()) {

            // Get smallest ListNode
            ListNode ListNode = pq.poll();

            // Save next ListNode before changing links
            ListNode next = ListNode.next;

            // Append to result
            tail.next = ListNode;
            tail = ListNode;

            // Add next ListNode from the same list
            if (next != null) {
                pq.offer(next);
            }
        }

        // Ensure the merged list ends properly
        tail.next = null;

        return dummy.next;
    }
}
