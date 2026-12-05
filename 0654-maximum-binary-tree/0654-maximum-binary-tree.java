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

    TreeNode buildTree(int[] nums,int low,int high){
        if(low>high) return null;
        int max_idx = -1;
        int max_ele = Integer.MIN_VALUE;
        for(int i=low;i<=high;i++){
            if(max_ele<nums[i]){
                max_ele = nums[i];
                max_idx = i;
            }
        }
        TreeNode root = new TreeNode(nums[max_idx]);
        root.left = buildTree(nums,low,max_idx-1);
        root.right = buildTree(nums,max_idx+1,high);
        return root;
    }

    public TreeNode constructMaximumBinaryTree(int[] nums) {
        TreeNode root = buildTree(nums,0,nums.length-1);
        return root;
    }
}