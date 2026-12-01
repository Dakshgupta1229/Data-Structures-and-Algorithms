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

    void traverse(TreeNode root,String str,int[] arr){
        if(root==null) return;
        if(root.left==null && root.right==null){
            str = str + Integer.toString(root.val);
            List<Integer> list = new ArrayList<>();
            for(int i=0;i<str.length();i++){
                int value = str.charAt(i) - 48;
                list.add(value);
            }
            for(int i=1;i<list.size();i++){
                int val1 = list.get(i);
                int val2 = list.get(i-1);
                list.set(i,2*val2+val1); 
            }
            if(list.size()>0) arr[0] = arr[0] + list.get(list.size()-1);
            return;
        }
        traverse(root.left,str+Integer.toString(root.val),arr);
        traverse(root.right,str+Integer.toString(root.val),arr);
        
    }

    public int sumRootToLeaf(TreeNode root) {
        int[] arr = {0};
        traverse(root,"",arr);
        return arr[0];
    }
}