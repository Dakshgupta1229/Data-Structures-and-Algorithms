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
    public ListNode removeNodes(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode temp = null;
        while(curr!=null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        int max_val = prev.val;
        temp = prev;
        while(temp!=null){
            if(temp.val<max_val){
                temp.val = -1;
            }
            else max_val = temp.val;
            temp = temp.next;
        }
        ListNode result = new ListNode(10);
        ListNode res = result;
        while(prev!=null){
            if(prev.val!=-1){
                result.next = prev;
                result = result.next;
            }
            prev = prev.next;
        }
        result.next = null;
        prev = null;
        curr = res.next;
        temp = null;
        while(curr!=null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }
}