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
        StringBuilder str = new StringBuilder();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(q.size()>0){
            TreeNode temp = q.peek();
            q.poll();
            if(temp!=null){
                String ss = Integer.toString(temp.val);
                str.append(ss);
                str.append(",");
            }
            else str.append("#,");
            if(temp!=null) q.offer(temp.left);
            if(temp!=null) q.offer(temp.right);
        }
        return str.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] str = data.split(",");
        if(str.length==1) return null;
        int i=1;
        int j=2;
        TreeNode root = new TreeNode(Integer.parseInt(str[0]));
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(i<str.length && q.size()>0){
            TreeNode temp = q.peek();
            q.poll();
            TreeNode left_tree = null;
            TreeNode right_tree = null;
            if(!str[i].equals("#")){
                left_tree = new TreeNode(Integer.parseInt(str[i]));
                q.offer(left_tree);
            }
            if(j<str.length && !str[j].equals("#")){
                right_tree = new TreeNode(Integer.parseInt(str[j]));
                q.offer(right_tree);
            }
            temp.left = left_tree;
            temp.right = right_tree;
            i+=2;
            j+=2;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));