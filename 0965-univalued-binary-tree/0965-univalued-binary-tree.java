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

    void traverse(TreeNode root,int val,int[] arr){
        if(root==null) return;
        if(root.val!=val){
            arr[0] = 1;
            return;
        }
        if(arr[0]==1) return;
        traverse(root.left,val,arr);
        traverse(root.right,val,arr);
    }

    public boolean isUnivalTree(TreeNode root) {
        int val = root.val;
        int[] arr = {0};
        traverse(root,val,arr);
        if(arr[0]==0) return true;
        return false;
    }
}