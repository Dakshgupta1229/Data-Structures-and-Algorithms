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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        if(head==null || head.next==null) return new int[]{-1,-1};
        List<Integer> list = new ArrayList<>();
        int val1 = head.val;
        int count = 1;
        head = head.next;
        while(head.next!=null){
            count++;
            int val2 = head.val;
            int val3 = head.next.val;
            if(val2>val1 && val2>val3) list.add(count);
            if(val2<val1 && val2<val3) list.add(count);
            val1 = val2;
            head = head.next;
        }
        if(list.size()==0 || list.size()==1) return new int[]{-1,-1};
        int max_distance = list.get(list.size()-1) - list.get(0);
        int min_distance = max_distance;
        for(int i=1;i<list.size();i++){
            int dist = list.get(i) - list.get(i-1);
            if(min_distance>dist) min_distance = dist;
        }
        return new int[]{min_distance,max_distance};
    }
}