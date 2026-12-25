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
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode list = slow.next;
        slow.next = null;
        ListNode prev = null;
        ListNode temp = null;
        ListNode curr = list;
        while(curr!=null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        ListNode result = new ListNode(10);
        ListNode r = result;
        while(head!=null && prev!=null){
            result.next = head;
            head = head.next;
            result = result.next;
            result.next = prev;
            prev = prev.next;
            result = result.next;
        }
        if(head!=null) result.next = head;
        if(prev!=null) result.next = prev;
        head = r.next;
    }
}