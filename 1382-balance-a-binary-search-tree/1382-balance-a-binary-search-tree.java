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

    void traverse(TreeNode root,List<Integer> list){
        if(root==null) return;
        traverse(root.left,list);
        list.add(root.val);
        traverse(root.right,list);
    }

    TreeNode buildTree(int low,int high,List<Integer> list){
        if(low>high) return null;
        int mid = low + (high-low)/2;
        TreeNode root = new TreeNode(list.get(mid));
        root.left = buildTree(low,mid-1,list);
        root.right = buildTree(mid+1,high,list);
        return root;
    }

    public TreeNode balanceBST(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        traverse(root,list);
        root = buildTree(0,list.size()-1,list);
        return root;
    }
}