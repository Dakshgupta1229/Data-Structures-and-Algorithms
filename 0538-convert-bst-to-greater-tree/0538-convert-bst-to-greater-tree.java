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

    void traverse(TreeNode root,int[] arr){
        if(root==null) return;
        arr[0] = arr[0] + root.val;
        traverse(root.left,arr);
        traverse(root.right,arr);
    }

    void traverse2(TreeNode root,int[] arr){
        if(root==null) return;
        traverse2(root.left,arr);
        int value = root.val;
        root.val = arr[0];
        arr[0] = arr[0] - value;
        traverse2(root.right,arr);
    }

    public TreeNode convertBST(TreeNode root) {
        int[] arr = {0};
        traverse(root,arr);
        traverse2(root,arr);
        return root;
    }
}