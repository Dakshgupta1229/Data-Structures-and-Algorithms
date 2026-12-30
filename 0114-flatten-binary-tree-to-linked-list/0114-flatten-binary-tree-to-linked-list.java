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

    void preorder(TreeNode root,List<TreeNode> list){
        if(root==null) return;
        list.add(root);
        preorder(root.left,list);
        preorder(root.right,list);
    }

    public void flatten(TreeNode root) {
        if(root==null) return;
        List<TreeNode> list = new ArrayList<>();
        preorder(root,list);
        TreeNode root2 = list.get(0);
        TreeNode result = root2;
        root2.left = null;
        root2.right = null;
        for(int i=1;i<list.size();i++){
            TreeNode temp = list.get(i);
            temp.left = null;
            temp.right = null;
            root2.right = temp;
            root2 = root2.right;
        }
        root = result;
    }
}