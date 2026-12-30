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

    int size(ListNode head){
        int count = 0;
        while(head!=null){
            count++;
            head = head.next;
        }
        return count;
    }

    public ListNode[] splitListToParts(ListNode head, int k) {
        ArrayList<ListNode> list = new ArrayList<>();
        int n = size(head);
        int parts = n/k;
        int extra = n%k;

        ListNode temp = head;
        int count = 1;
        while(head!=null){
            boolean flag = true;
            if(extra>0){
                if(count==(parts+1)){
                    flag = false;
                    ListNode temp2 = head;
                    head = head.next;
                    temp2.next = null;
                    list.add(temp);
                    temp = head;
                    extra--;
                    count=1;
                }
            }
            if(count==(parts) && extra<=0){
                flag = false;
                ListNode temp2 = head;
                head = head.next;
                temp2.next = null;
                list.add(temp);
                temp = head;
                count = 1;
            }
            if(flag==true){
                head = head.next;
                count++;
            }
        }
        while(list.size()<k) list.add(null);
        ListNode[] result = new ListNode[list.size()];
        for(int i=0;i<list.size();i++){
            ListNode temp2 = list.get(i);
            result[i] = temp2;
        }
        return result;
    }
}