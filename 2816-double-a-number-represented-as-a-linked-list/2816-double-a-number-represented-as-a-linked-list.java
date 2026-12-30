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
    public ListNode doubleIt(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode temp = null;
        while(curr!=null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        ListNode result = new ListNode(10);
        ListNode r = result;
        int carry = 0;
        while(prev!=null){
            int sum = prev.val + prev.val + carry;
            int digit = sum%10;
            sum = sum/10;
            if(sum!=0) carry = sum;
            else carry = 0;
            result.next = new ListNode(digit);
            result = result.next;
            prev = prev.next;
        }
        if(carry!=0){
            result.next = new ListNode(carry);
        }
        prev = null;
        curr = r.next;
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