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
    public ListNode reverseKGroup(ListNode head, int k) {
        // Dummy node before the head
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Points to the node before the current group
        ListNode groupPrev = dummy;

        while (true) {

            // Find the kth node of the current group
            ListNode kth = getKthNode(groupPrev, k);

            // Not enough nodes remaining
            if (kth == null) {
                break;
            }

            // Save the node after this group
            ListNode groupNext = kth.next;

            // Reverse the current group
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;

            while (curr != groupNext) {

                ListNode temp = curr.next;

                curr.next = prev;

                prev = curr;
                curr = temp;
            }

            // Connect previous group to the reversed group
            ListNode temp = groupPrev.next;
            groupPrev.next = kth;

            // Move groupPrev to the end of the reversed group
            groupPrev = temp;
        }

        return dummy.next;
    }

    // Find kth node from groupPrev
    private static ListNode getKthNode(ListNode groupPrev, int k) {

        ListNode curr = groupPrev;

        for (int i = 0; i < k; i++) {

            curr = curr.next;

            if (curr == null) {
                return null;
            }
        }

        return curr;
    }
}
