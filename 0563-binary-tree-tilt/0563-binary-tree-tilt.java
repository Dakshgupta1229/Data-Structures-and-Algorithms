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

    void traverse2(TreeNode root,int[] arr){
        if(root==null) return;
        arr[0] = arr[0] + root.val;
        traverse2(root.left,arr);
        traverse2(root.right,arr);
    }

    void traverse(TreeNode root,int[] arr){
        if(root==null) return;
        int[] arr1 = {0};
        traverse2(root.left,arr1);
        int[] arr2 = {0};
        traverse2(root.right,arr2);
        arr[0] = arr[0] + Math.abs(arr1[0] - arr2[0]);
        traverse(root.left,arr);
        traverse(root.right,arr);
    }

    public int findTilt(TreeNode root) {
        int[] arr = {0};
        traverse(root,arr);
        return arr[0];
    }
}