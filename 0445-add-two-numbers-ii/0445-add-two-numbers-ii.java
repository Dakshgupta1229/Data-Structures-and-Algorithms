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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode prev1 = null;
        ListNode curr1 = l1;
        ListNode temp1 = l1;
        while(curr1!=null){
            temp1 = curr1.next;
            curr1.next = prev1;
            prev1 = curr1;
            curr1 = temp1;
        }
        ListNode prev2 = null;
        ListNode curr2 = l2;
        ListNode temp2 = l2;
        while(curr2!=null){
            temp2 = curr2.next;
            curr2.next = prev2;
            prev2 = curr2;
            curr2 = temp2;
        }
        int carry = 0;
        ListNode result = new ListNode(10);
        ListNode r = result;
        while(prev1!=null && prev2!=null){
            int sum = prev1.val + prev2.val + carry;
            int digit = sum%10;
            sum = sum/10;
            if(sum!=0) carry = sum;
            else carry = 0;
            result.next = new ListNode(digit);
            result = result.next;
            prev1 = prev1.next;
            prev2 = prev2.next;
        }
        while(prev1!=null){
            int sum = prev1.val + carry;
            int digit = sum%10;
            sum = sum/10;
            if(sum!=0) carry = sum;
            else carry = 0;
            result.next = new ListNode(digit);
            result = result.next;
            prev1 = prev1.next;
        }
        while(prev2!=null){
            int sum = prev2.val + carry;
            int digit = sum%10;
            sum = sum/10;
            if(sum!=0) carry = sum;
            else carry = 0;
            result.next = new ListNode(digit);
            result = result.next;
            prev2 = prev2.next;
        }
        if(carry!=0){
            ListNode t = new ListNode(carry);
            result.next = t;
        }
        prev1 = null;
        curr1 = r.next;
        temp1 = r.next;
        while(curr1!=null){
            temp1 = curr1.next;
            curr1.next = prev1;
            prev1 = curr1;
            curr1 = temp1;
        }
        return prev1;
    }
}