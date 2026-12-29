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
    public ListNode deleteDuplicates(ListNode head) {
        Map<Integer,Integer> map = new TreeMap<>();
        while(head!=null){
            if(!map.containsKey(head.val)) map.put(head.val,1);
            else map.put(head.val,map.get(head.val)+1);
            head = head.next;
        }
        ListNode result = new ListNode(10);
        ListNode r = result;
        for(Integer p:map.keySet()){
            if(map.get(p)==1){
                result.next = new ListNode(p);
                result = result.next;
            }
        }
        return r.next;

    }
}