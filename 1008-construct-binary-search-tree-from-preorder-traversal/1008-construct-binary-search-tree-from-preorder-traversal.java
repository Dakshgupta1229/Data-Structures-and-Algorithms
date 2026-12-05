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

    TreeNode buildTree(TreeNode root,int target){
        if(root==null) return new TreeNode(target);
        if(root.val>target) root.left = buildTree(root.left,target);
        else root.right = buildTree(root.right,target);
        return root;
    }

    public TreeNode bstFromPreorder(int[] preorder) {
        TreeNode root = null;
        for(int i=0;i<preorder.length;i++){
            root = buildTree(root,preorder[i]);
        }
        return root;
    }
}