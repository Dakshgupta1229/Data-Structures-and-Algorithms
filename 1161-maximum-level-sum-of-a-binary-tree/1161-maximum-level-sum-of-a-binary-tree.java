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
    public int maxLevelSum(TreeNode root) {
        int idx = -1;
        int max_sum = Integer.MIN_VALUE;
        int count = 1;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(q.size()>0){
            int n = q.size();
            int sum = 0;
            for(int i=0;i<n;i++){
                TreeNode temp = q.peek();
                sum = sum + temp.val;
                q.poll();
                if(temp.left!=null) q.offer(temp.left);
                if(temp.right!=null) q.offer(temp.right);
            }
            if(max_sum<sum){
                max_sum = sum;
                idx = count;
            }
            count++;
        }
        return idx;
    }
}