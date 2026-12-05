/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null) return root;
        if(root==p || root==q) return root;
        TreeNode left_tree = lowestCommonAncestor(root.left,p,q);
        TreeNode right_tree = lowestCommonAncestor(root.right,p,q);
        if(left_tree!=null && right_tree!=null) return root;
        if(left_tree!=null) return left_tree;
        return right_tree;
    }
}