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

    void traverse2(TreeNode root,long sum,int targetSum,int[] arr){
        if(root==null) return;
        sum = sum + (long)root.val;
        if(sum==(long)targetSum) arr[0] = arr[0] + 1;
        traverse2(root.left,sum,targetSum,arr);
        traverse2(root.right,sum,targetSum,arr);
    }

    void traverse(TreeNode root,int targetSum,int[] arr){
        if(root==null) return;
        traverse2(root,(long)0,targetSum,arr);
        traverse(root.left,targetSum,arr);
        traverse(root.right,targetSum,arr);
    }

    public int pathSum(TreeNode root, int targetSum) {
        int[] arr = {0};
        traverse(root,targetSum,arr);
        return arr[0];
    }
}