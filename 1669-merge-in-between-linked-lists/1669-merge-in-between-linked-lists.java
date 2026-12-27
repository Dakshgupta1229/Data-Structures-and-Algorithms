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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        int count = 0;
        ListNode first = null;
        ListNode second = null;
        first = list1;
        ListNode res = first;
        while(list1!=null){
            if(count==a-1){
                ListNode temp = list1;
                list1 = list1.next;
                temp.next = null;
            }
            else if(count==b+1){
                second = list1;
                list1 = list1.next;
            }
            else list1 = list1.next;
            count++;
        }
        while(first.next!=null){
            first = first.next;
        }
        first.next = list2;
        ListNode tt = list2;
        while(tt.next!=null) tt = tt.next;
        tt.next = second;
        return res;
    }
}