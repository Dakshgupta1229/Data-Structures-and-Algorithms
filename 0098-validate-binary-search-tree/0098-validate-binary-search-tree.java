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

    void traverse(TreeNode root,long min_value,long max_value,int[] arr){
        if(root==null) return;
        if((long)root.val<=min_value || (long)root.val>=max_value){
            arr[0] = 1;
            return;
        }
        if(arr[0]==1) return;
        traverse(root.left,min_value,(long)root.val,arr);
        traverse(root.right,(long)root.val,max_value,arr);
    }

    public boolean isValidBST(TreeNode root) {
        int[] arr = {0};
        traverse(root,Long.MIN_VALUE,Long.MAX_VALUE,arr);
        if(arr[0]==0) return true;
        return false;
    }
}