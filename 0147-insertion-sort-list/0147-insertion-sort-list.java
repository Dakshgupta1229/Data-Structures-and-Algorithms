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

    ListNode merge(ListNode list1,ListNode list2){
        ListNode result = new ListNode(10);
        ListNode r = result;
        while(list1!=null && list2!=null){
            if(list1.val<list2.val){
                result.next = list1;
                list1 = list1.next;
            }
            else{
                result.next = list2;
                list2 = list2.next;
            }
            result = result.next;
        }
        if(list1!=null) result.next = list1;
        if(list2!=null) result.next = list2;
        return r.next;
    }

    public ListNode insertionSortList(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode temp = slow.next;
        slow.next = null;
        ListNode list1 = insertionSortList(head);
        ListNode list2 = insertionSortList(temp);
        ListNode result = merge(list1,list2);
        return result;
    }
}