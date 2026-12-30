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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left==right) return head;
        ListNode result = head;
        ListNode first = null;
        ListNode second = null;
        ListNode third = null;
        ListNode fourth = null;
        int count = 1;
        while(head!=null){
            if(count==left-1) first = head;
            if(count==left) second = head;
            if(count==right) third = head;
            if(count==right+1) fourth = head;
            head = head.next;
            count++;
        }
        if(left==1){
            third.next = null;
            ListNode prev = null;
            ListNode temp = null;
            ListNode curr = second;
            while(curr!=null){
                temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }
            ListNode temp2 = prev;
            while(temp2.next!=null) temp2 = temp2.next;
            temp2.next = fourth;
            return prev;
        }
        first.next = null;
        third.next = null;
        ListNode prev = null;
        ListNode curr = second;
        ListNode temp = second;
        while(curr!=null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        first.next = prev;
        ListNode temp2 = prev;
        while(temp2.next!=null) temp2 = temp2.next;
        temp2.next = fourth;
        return result;
    }
}