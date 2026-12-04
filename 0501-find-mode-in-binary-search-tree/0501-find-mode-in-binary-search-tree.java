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

    void traverse(TreeNode root,Map<Integer,Integer> map){
        if(root==null) return;
        if(!map.containsKey(root.val)) map.put(root.val,1);
        else map.put(root.val,map.get(root.val)+1);
        traverse(root.left,map);
        traverse(root.right,map);
    }

    public int[] findMode(TreeNode root) {
        Map<Integer,Integer> map = new HashMap<>();
        traverse(root,map);
        int max_freq = 0;
        for(Integer p:map.keySet()){
            if(max_freq<map.get(p)) max_freq = map.get(p);
        }
        List<Integer> list = new ArrayList<>();
        for(Integer p:map.keySet()){
            if(max_freq==map.get(p)) list.add(p);
        }
        int[] arr = new int[list.size()];
        for(int i=0;i<arr.length;i++){
            arr[i] = list.get(i);
        }
        return arr;
    }
}