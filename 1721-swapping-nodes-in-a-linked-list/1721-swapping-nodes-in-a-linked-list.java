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

    int size(ListNode head){
        int count = 0;
        while(head!=null){
            count++;
            head = head.next;
        }
        return count;
    }

    public ListNode swapNodes(ListNode head, int k) {
        int n = size(head);
        ListNode first = null;
        ListNode second = null;
        ListNode temp = head;
        for(int i=0;i<n;i++){
            if((i+1)==k){
                first = head;
            }
            if(i==(n-k)) second = head;
            head = head.next;
        }
        int value = first.val;
        first.val = second.val;
        second.val = value;
        return temp;
    }
}