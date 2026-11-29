/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node list = new Node(10);
        Node l = list;
        Node temp = head;
        while(temp!=null){
            Node t = new Node(temp.val);
            list.next = t;
            list = list.next;
            temp = temp.next;
        }
        l = l.next;
        Node list2 = head;
        Node list3 = l;
        Node list4 = new Node(10);
        Node list5 = list4;
        while(list2!=null && list3!=null){
            list4.next = list2;
            list4 = list4.next;
            list2 = list2.next;
            list4.next = list3;
            list4 = list4.next;
            list3 = list3.next;
        }
        list4.next = null;
        list5 = list5.next;
        Node temp7 = list5;
        while(list5!=null){
            Node tt = list5;
            if(list5.random==null) list5.next.random = null;
            else{
                list5.next.random = list5.random.next;
            }
            list5 = list5.next.next;
        }
        Node original = new Node(10);
        Node o = original;
        Node result = new Node(10);
        Node r = result;
        while(temp7!=null){
            original.next = temp7;
            original = original.next;
            temp7 = temp7.next;
            result.next = temp7;
            result = result.next;
            temp7 = temp7.next;
        }
        if(original!=null) original.next = null;
        if(result!=null) result.next = null;
        System.out.println();
        head = o.next;
        return r.next;
    }
}