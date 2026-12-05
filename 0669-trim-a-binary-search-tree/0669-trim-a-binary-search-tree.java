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

    void traverse(TreeNode root,int low,int high,List<Integer> list){
        if(root==null) return;
        if(root.val>=low && root.val<=high) list.add(root.val);
        traverse(root.left,low,high,list);
        traverse(root.right,low,high,list);
    }

    TreeNode buildTree(TreeNode root,int target){
        if(root==null) return new TreeNode(target);
        if(root.val>target) root.left = buildTree(root.left,target);
        else root.right = buildTree(root.right,target);
        return root;
    }

    public TreeNode trimBST(TreeNode root, int low, int high) {
        List<Integer> list = new ArrayList<>();
        traverse(root,low,high,list);
        root = null;
        for(int i=0;i<list.size();i++){
            root = buildTree(root,list.get(i));
        }
        return root;
    }
}