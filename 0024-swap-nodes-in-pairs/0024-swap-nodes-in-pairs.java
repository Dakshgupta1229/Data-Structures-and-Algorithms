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
    public ListNode swapPairs(ListNode head) {
        List<ListNode> list = new ArrayList<>();
        while(head!=null){
            ListNode temp = head;
            head = head.next;
            temp.next = null;
            list.add(temp);
        }
        int i=0;
        ListNode result = new ListNode(10);
        ListNode r = result;
        while(i<list.size()){
            ListNode temp1 = list.get(i);
            ListNode temp2 = null;
            if(i+1<list.size()){
                temp2 = list.get(i+1);
            }
            if(i+1<list.size() && temp2!=null){
                result.next = temp2;
                result = result.next;
            }
            result.next = temp1;
            result = result.next;
            i+=2;
        }
        return r.next;
    }
}