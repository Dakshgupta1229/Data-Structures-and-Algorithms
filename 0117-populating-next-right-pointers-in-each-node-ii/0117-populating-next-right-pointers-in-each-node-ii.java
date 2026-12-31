/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if(root==null) return root;
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while(q.size()>0){
            int n = q.size();
            List<Node> list = new ArrayList<>();
            for(int i=0;i<n;i++){
                Node temp = q.peek();
                q.poll();
                list.add(temp);
                if(temp.left!=null) q.offer(temp.left);
                if(temp.right!=null) q.offer(temp.right);
            }
            if(list.size()==1){
                Node temp = list.get(0);
                temp.next = null;
            }
            for(int i=0;i<list.size()-1;i++){
                Node temp1 = list.get(i);
                Node temp2 = list.get(i+1);
                temp1.next = temp2;
                temp2.next = null;
            }
        }
        return root;
    }
}