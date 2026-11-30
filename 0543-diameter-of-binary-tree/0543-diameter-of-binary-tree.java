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

    int level(TreeNode root){
        if(root==null) return 0;
        return 1 + Math.max(level(root.left),level(root.right));
    }

    void traverse(TreeNode root,int[] arr){
        if(root==null) return;
        int sum = level(root.left) + level(root.right);
        if(arr[0]<sum) arr[0] = sum;
        traverse(root.left,arr);
        traverse(root.right,arr);
    }

    public int diameterOfBinaryTree(TreeNode root) {
        int[] arr = {0};
        traverse(root,arr);
        return arr[0];
    }
}