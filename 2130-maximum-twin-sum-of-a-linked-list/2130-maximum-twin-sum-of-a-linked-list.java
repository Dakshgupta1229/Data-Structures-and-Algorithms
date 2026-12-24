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
    public int pairSum(ListNode head) {
        ArrayList<Integer> list = new ArrayList<>();
        while(head!=null){
            list.add(head.val);
            head = head.next;
        }
        int max_sum = 0;
        for(int i=0;i<=list.size()/2;i++){
            int sum = list.get(i) + list.get(list.size()-i-1);
            if(max_sum<sum) max_sum = sum;
        }
        return max_sum;
    }
}