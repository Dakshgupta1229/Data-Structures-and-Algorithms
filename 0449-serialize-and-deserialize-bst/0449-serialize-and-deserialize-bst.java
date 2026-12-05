/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root==null) return "#";
        StringBuffer str = new StringBuffer();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(q.size()>0){
            TreeNode temp = q.peek();
            q.poll();
            if(temp!=null){
                int value = temp.val;
                str.append(Integer.toString(value));
                str.append(",");
            }
            else{
                str.append("#");
                str.append(",");
            }
            if(temp!=null) q.offer(temp.left);
            if(temp!=null) q.offer(temp.right);
        }
        return str.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data.length()==1) return null;
        String[] str = data.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(str[0]));
        int i=1;
        int j=2;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(i<str.length && q.size()>0){
            TreeNode temp = q.peek();
            q.poll();
            TreeNode left_tree = null;
            TreeNode right_tree = null;
            if(!str[i].equals("#")) left_tree = new TreeNode(Integer.parseInt(str[i]));
            if(j<str.length && !str[j].equals("#")) right_tree = new TreeNode(Integer.parseInt(str[j]));
            temp.left = left_tree;
            temp.right = right_tree;
            if(left_tree!=null) q.offer(left_tree);
            if(right_tree!=null) q.offer(right_tree);
            i+=2;
            j+=2;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// String tree = ser.serialize(root);
// TreeNode ans = deser.deserialize(tree);
// return ans;