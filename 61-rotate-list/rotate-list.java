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
    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        ListNode curr = head;
        int length = 1;

        // Find the length and last node
        while (curr.next != null) {
            curr = curr.next;
            length++;
        }

        // Connect last node to head
        curr.next = head;

        // Find new tail position
        k = k % length;

        int steps = length - k;

        curr = head;

        for (int i = 1; i < steps; i++) {
            curr = curr.next;
        }

        // Set new head
        ListNode newHead = curr.next;

        // Break the circle
        curr.next = null;

        return newHead;
    }
}
