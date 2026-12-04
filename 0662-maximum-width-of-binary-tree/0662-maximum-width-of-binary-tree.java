/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Pair{
    TreeNode first;
    int second;
    Pair(TreeNode first,int second){
        this.first = first;
        this.second = second;
    }
}
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root,0));
        int max_width = 0;
        while(q.size()>0){
            ArrayList<Integer> list = new ArrayList<>();
            int n = q.size();
            int min_val = q.peek().second;
            for(int i=0;i<n;i++){
                TreeNode temp = q.peek().first;
                int index_number = q.peek().second;
                list.add(index_number);
                q.poll();
                if(temp.left!=null) q.offer(new Pair(temp.left,(2*(index_number-min_val)+1)));
                if(temp.right!=null) q.offer(new Pair(temp.right,(2*(index_number-min_val)+2)));
            }
            int diff = list.get(list.size()-1) - list.get(0) + 1;
            if(max_width<diff) max_width = diff;
        }
        return max_width;
    }
}