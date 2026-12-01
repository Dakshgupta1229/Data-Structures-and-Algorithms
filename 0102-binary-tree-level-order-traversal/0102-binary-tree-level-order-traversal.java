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
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        if(root==null) return new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(q.size()>0){
            int n = q.size();
            List<Integer> list2 = new ArrayList<>();
            for(int i=0;i<n;i++){
                TreeNode ele = q.peek();
                list2.add(ele.val);
                q.poll();
                if(ele.left!=null) q.offer(ele.left);
                if(ele.right!=null) q.offer(ele.right);
            }
            list.add(list2);
        }
        return list;
    }
}