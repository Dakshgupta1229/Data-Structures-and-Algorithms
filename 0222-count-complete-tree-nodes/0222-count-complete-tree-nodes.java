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

    int left_side(TreeNode root){
        if(root==null) return 0;
        return 1 + left_side(root.left);
    }

    int right_side(TreeNode root){
        if(root==null) return 0;
        return 1 + right_side(root.right);
    }

    public int countNodes(TreeNode root) {
        if(root==null) return 0;
        int left_tree = left_side(root);
        int right_tree = right_side(root);
        if(left_tree==right_tree) return ((int)Math.pow(2,left_tree) - 1);
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}