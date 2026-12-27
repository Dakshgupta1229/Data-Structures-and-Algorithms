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
    public ListNode mergeNodes(ListNode head) {
        List<Integer> list = new ArrayList<>();
        int sum = 0;
        int count = 0;
        while(head!=null){
            if(head.val==0) count++;
            if(count==2){
                list.add(sum);
                count--;
                sum = 0;
            }
            sum = sum + head.val;
            head = head.next;
        }
        ListNode result = new ListNode(10);
        ListNode r = result;
        for(int i=0;i<list.size();i++){
            ListNode temp = new ListNode(list.get(i));
            result.next = temp;
            result = result.next;
        }
        return r.next;
    }
}