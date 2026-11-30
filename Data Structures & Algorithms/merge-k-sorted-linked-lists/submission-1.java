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

        // Add first node of every non-empty list
        for (ListNode node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }

        // Dummy node
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        // Process until heap becomes empty
        while (!pq.isEmpty()) {

            // Get smallest node
            ListNode node = pq.poll();

            // Save next node before changing links
            ListNode next = node.next;

            // Append to result
            tail.next = node;
            tail = node;

            // Add next node from the same list
            if (next != null) {
                pq.offer(next);
            }
        }

        // Ensure the merged list ends properly
        tail.next = null;

        return dummy.next;
    }
}