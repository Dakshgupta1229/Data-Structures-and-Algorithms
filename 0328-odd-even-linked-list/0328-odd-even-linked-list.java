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
    public ListNode oddEvenList(ListNode head) {
        ListNode odd = new ListNode(10);
        ListNode o = odd;
        ListNode even = new ListNode(10);
        ListNode e = even;
        int count = 1;
        while(head!=null){
            if(count%2!=0){
                odd.next = head;
                head = head.next;
                odd = odd.next;
            }
            else{
                even.next = head;
                head = head.next;
                even = even.next;
            }
            count++;
        }
        odd.next = e.next;
        even.next = null;
        return o.next;
    }
}