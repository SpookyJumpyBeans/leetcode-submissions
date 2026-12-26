// 2095. Delete the Middle Node of a Linked List
// https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/
// Medium | Java | Accepted 2026-12-25
// Runtime 4 ms | Memory 202.3 MB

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
    public ListNode deleteMiddle(ListNode head) {
        if(head.next==null)
        {
            return null;
        }
        ListNode temp = head;
        ListNode prev = null;
        ListNode faster = head;
        while(faster!=null && faster.next!=null)
        {
            prev = temp;
            temp = temp.next;
            faster = faster.next.next;
        }
        prev.next = temp.next;
        return head;
    }
}
