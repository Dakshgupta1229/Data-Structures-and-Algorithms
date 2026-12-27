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

    int hcf(int num1,int num2){
        while(num1>0 && num2>0){
            if(num1>num2) num1 = num1%num2;
            else num2 = num2%num1;
        }
        if(num1!=0) return num1;
        return num2;
    }

    public ListNode insertGreatestCommonDivisors(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode temp = head;
        int val1 = temp.val;
        int val2 = -1;
        temp = temp.next;
        List<Integer> list = new ArrayList<>();
        while(temp!=null){
            val2 = temp.val;
            int divisor = hcf(val1,val2);
            list.add(divisor);
            val1 = val2;
            temp = temp.next;
        }
        int index = 0;
        ListNode result = new ListNode(10);
        ListNode r = result;
        while(index<list.size()){
            ListNode t = new ListNode(list.get(index));
            index++;
            result.next = head;
            result = result.next;
            head = head.next;
            result.next = t;
            result = result.next;
        }
        if(head!=null) result.next = head;
        return r.next;
    }
}