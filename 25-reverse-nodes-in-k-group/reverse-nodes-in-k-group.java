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
        int n = 0;
        ListNode start = head;
        while(start != null) {
            start = start.next;
            n++;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        start = dummy;
        while(n >= k) {
            ListNode prev = null;
            ListNode curr = start.next;
            ListNode tail = curr;
            for(int i = 0;i < k;i++) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            tail.next = curr;
            start.next = prev;
            start = tail;
            n -= k;
        }
        return dummy.next;
    }
}