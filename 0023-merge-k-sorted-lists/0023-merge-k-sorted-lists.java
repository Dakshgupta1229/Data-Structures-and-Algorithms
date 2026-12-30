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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0) return null;
        ArrayList<ListNode> list = new ArrayList<>();
        for(int i=0;i<lists.length;i++){
            list.add(lists[i]);
        }
        while(list.size()>1){
            ListNode temp1 = list.get(list.size()-1);
            ListNode temp2 = list.get(list.size()-2);
            list.remove(list.size()-1);
            list.remove(list.size()-1);
            ListNode result = new ListNode(10);
            ListNode r = result;
            while(temp1!=null && temp2!=null){
                if(temp1.val<temp2.val){
                    result.next = temp1;
                    temp1 = temp1.next;
                }
                else{
                    result.next = temp2;
                    temp2 = temp2.next;
                }
                result = result.next;
            }
            if(temp1!=null) result.next = temp1;
            if(temp2!=null) result.next = temp2;
            list.add(r.next);
        }
        return list.get(0);
    }
}