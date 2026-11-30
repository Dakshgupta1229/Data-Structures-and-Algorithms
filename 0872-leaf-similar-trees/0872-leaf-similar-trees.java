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

    void traverse(TreeNode root,StringBuilder str){
        if(root==null) return;
        if(root.left==null && root.right==null){
            str.append(Integer.toString(root.val));
            str.append("->");
            return;
        }
        traverse(root.left,str);
        traverse(root.right,str);
    }

    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        StringBuilder str1 = new StringBuilder();
        StringBuilder str2 = new StringBuilder();
        traverse(root1,str1);
        traverse(root2,str2);
        String str3 = str1.toString();
        String str4 = str2.toString();
        if(str3.equals(str4)) return true;
        return false;
    }
}