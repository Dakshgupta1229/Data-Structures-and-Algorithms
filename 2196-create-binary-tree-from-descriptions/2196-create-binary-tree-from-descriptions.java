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
    public TreeNode createBinaryTree(int[][] descriptions) {
        Map<Integer,TreeNode> map = new HashMap<>();
        for(int i=0;i<descriptions.length;i++){
            int parent = descriptions[i][0];
            int left_child = descriptions[i][1];
            int check = descriptions[i][2];
            TreeNode temp = new TreeNode(left_child);
            map.put(left_child,temp);
        }
        TreeNode root = null;
        for(int i=0;i<descriptions.length;i++){
            int parent = descriptions[i][0];
            int left_child = descriptions[i][1];
            int check = descriptions[i][2];
            if(!map.containsKey(parent)){
                root = new TreeNode(parent);
                map.put(parent,root);
            }
            TreeNode first = map.get(parent);
            TreeNode second = map.get(left_child);
            if(check==1) first.left = second;
            else first.right = second;
        }
        return root;

    }
}