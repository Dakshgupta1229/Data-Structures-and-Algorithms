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

    void traverse(TreeNode root,List<TreeNode> list){
        if(root==null) return;
        list.add(root);
        traverse(root.left,list);
        traverse(root.right,list);
    }

    public void flatten(TreeNode root) {
        List<TreeNode> list = new ArrayList<>();
        traverse(root,list);
        TreeNode newroot = new TreeNode(10);
        TreeNode t = newroot;
        for(int i=0;i<list.size();i++){
            TreeNode temp = list.get(i);
            temp.left = null;
            temp.right = null;
            newroot.right = temp;
            newroot = newroot.right;
        }
        root = t.right;
    }
}