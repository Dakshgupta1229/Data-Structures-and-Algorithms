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
    void traverse2(TreeNode root,List<Integer> list,int[] arr){
        if(root==null) return;
        traverse2(root.left,list,arr);
        root.val = list.get(arr[0]);
        arr[0] = arr[0] + 1;
        traverse2(root.right,list,arr);
    }

    public void recoverTree(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        traverse(root,list);
        Collections.sort(list);
        int[] arr = {0};
        traverse2(root,list,arr);
    }
}