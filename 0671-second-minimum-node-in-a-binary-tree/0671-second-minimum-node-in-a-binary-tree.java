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

    void preorder_traversal(TreeNode root,List<Integer> list){
        if(root==null) return;
        list.add(root.val);
        preorder_traversal(root.left,list);
        preorder_traversal(root.right,list);
    }

    public int findSecondMinimumValue(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        preorder_traversal(root,list);
        long min_ele = Long.MAX_VALUE;
        for(int i=0;i<list.size();i++){
            if(min_ele>(long)list.get(i)) min_ele = (long)list.get(i);
        }
        long s_min = Long.MAX_VALUE;
        for(int i=0;i<list.size();i++){
            if(s_min>(long)list.get(i) && (long)list.get(i)!=min_ele){
                s_min = list.get(i);
            }
        }
        if(s_min==Long.MAX_VALUE) return -1;
        return (int)s_min;
    }
}