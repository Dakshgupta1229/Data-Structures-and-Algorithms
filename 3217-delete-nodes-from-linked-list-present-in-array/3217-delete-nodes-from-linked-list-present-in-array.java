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
    public ListNode modifiedList(int[] nums, ListNode head) {
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        ListNode result = new ListNode(10);
        ListNode res = result;
        while(head!=null){
            int ele = head.val;
            if(!set.contains(ele)){
                result.next = head;
                result = result.next;
            }
            head = head.next;
        }
        result.next = null;
        return res.next;
    }
}