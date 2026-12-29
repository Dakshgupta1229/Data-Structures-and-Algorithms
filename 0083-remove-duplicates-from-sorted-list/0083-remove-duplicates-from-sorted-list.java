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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode result = new ListNode(1000);
        ListNode r = result;
        while(head!=null){
            if(result.val!=head.val){
                result.next = head;
                result = result.next;
            }
            head = head.next;
        }
        result.next = null;
        return r.next;
    }
}