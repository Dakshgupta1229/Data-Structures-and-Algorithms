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
    public ListNode partition(ListNode head, int x) {
        ListNode less = new ListNode(10);
        ListNode l = less;
        ListNode greater = new ListNode(10);
        ListNode g = greater;
        while(head!=null){
            if(head.val<x){
                less.next = head;
                head = head.next;
                less = less.next;
            }
            else{
                greater.next = head;
                head = head.next;
                greater = greater.next;
            }
        }
        greater.next = null;
        less.next = g.next;
        return l.next;
    }
}