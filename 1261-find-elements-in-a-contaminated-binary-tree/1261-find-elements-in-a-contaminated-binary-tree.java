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
class FindElements {

    TreeNode root;
    public FindElements(TreeNode root) {
        this.root = root;
        root.val = 0;
        traverse(root);
    }

    void traverse(TreeNode root){
        if(root==null) return;
        int root_val = root.val;
        if(root.left!=null) root.left.val = 2 * root_val + 1;
        if(root.right!=null) root.right.val = 2 * root_val + 2;
        traverse(root.left);
        traverse(root.right);
    }

    boolean traverse2(TreeNode root,int target){
        if(root==null) return false;
        if(root.val==target) return true;
        boolean left_tree = traverse2(root.left,target);
        if(left_tree!=false) return true;
        return traverse2(root.right,target);
    }
    
    public boolean find(int target) {
        return traverse2(root,target);
    }
}

/**
 * Your FindElements object will be instantiated and called as such:
 * FindElements obj = new FindElements(root);
 * boolean param_1 = obj.find(target);
 */