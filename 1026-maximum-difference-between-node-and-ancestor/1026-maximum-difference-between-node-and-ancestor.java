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

    void traverse2(TreeNode root,int[] arr1,int[] arr2){
        if(root==null) return;
        if(arr1[0]<root.val) arr1[0] = root.val;
        if(arr2[0]>root.val) arr2[0] = root.val;
        traverse2(root.left,arr1,arr2);
        traverse2(root.right,arr1,arr2);
    }

    void traverse(TreeNode root,int[] arr){
        if(root==null) return;
        int[] arr1 = {Integer.MIN_VALUE};
        int[] arr2 = {Integer.MAX_VALUE};
        traverse2(root,arr1,arr2);
        if(arr[0]<Math.abs(root.val - arr1[0])) arr[0] = Math.abs(root.val - arr1[0]);
        if(arr[0]<Math.abs(root.val - arr2[0])) arr[0] = Math.abs(root.val - arr2[0]);
        traverse(root.left,arr);
        traverse(root.right,arr);
    }

    public int maxAncestorDiff(TreeNode root) {
        int[] arr = {0};
        traverse(root,arr);
        return arr[0];
    }
}