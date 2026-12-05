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
    public int minimumOperations(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int count = 0;
        while(q.size()>0){
            int n = q.size();
            List<Integer> list = new ArrayList<>();
            Map<Integer,Integer> map = new HashMap<>();
            for(int i=0;i<n;i++){
                TreeNode temp = q.peek();
                q.poll();
                list.add(temp.val);
                map.put(temp.val,i);
                if(temp.left!=null) q.offer(temp.left);
                if(temp.right!=null) q.offer(temp.right);
            }
            List<Integer> list2 = new ArrayList<>(list);
            Collections.sort(list2);
            for(int i=0;i<list.size();i++){
                int ele = list.get(i);
                int ele2 = list2.get(i);
                if(ele!=ele2){
                    int temp = map.get(ele2);
                    list.set(i,list.get(temp));
                    list.set(temp,ele);
                    count++;
                    map.put(ele,temp);
                    map.put(ele2,i);
                }
            }
        }
        return count;
    }
}