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

    int max_path(TreeNode root,int[] arr){
        if(root==null) return 0;
        int left_sum = Math.max(0,max_path(root.left,arr));
        int right_sum = Math.max(0,max_path(root.right,arr));
        arr[0] = Math.max(arr[0],root.val + left_sum + right_sum);
        return root.val + Math.max(left_sum,right_sum);
    }

    public int maxPathSum(TreeNode root) {
        int[] arr = {Integer.MIN_VALUE};
        max_path(root,arr);
        return arr[0];
    }
}