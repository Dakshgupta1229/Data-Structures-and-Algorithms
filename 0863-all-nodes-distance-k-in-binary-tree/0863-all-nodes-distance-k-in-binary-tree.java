/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Pair{
    TreeNode key;
    int value;
    Pair(TreeNode key,int value){
        this.key = key;
        this.value = value;
    }
}

class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode,TreeNode> map = new HashMap<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(q.size()>0){
            TreeNode temp = q.peek();
            q.poll();
            if(temp.left!=null){
                map.put(temp.left,temp);
                q.offer(temp.left);
            }
            if(temp.right!=null){
                map.put(temp.right,temp);
                q.offer(temp.right);
            }
        }
        Queue<Pair> q2 = new LinkedList<>();
        q2.offer(new Pair(target,0));
        List<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        set.add(target.val);
        while(q2.size()>0){
            TreeNode temp = q2.peek().key;
            int distance = q2.peek().value;
            q2.poll();
            if(distance==k) list.add(temp.val);
            if(temp.left!=null && !set.contains(temp.left.val)){
                q2.offer(new Pair(temp.left,(distance+1)));
                set.add(temp.left.val);
            }
            if(temp.right!=null && !set.contains(temp.right.val)){
                q2.offer(new Pair(temp.right,(distance+1)));
                set.add(temp.right.val);
            }
            if(map.get(temp)!=null && !set.contains(map.get(temp).val)){
                q2.offer(new Pair(map.get(temp),distance+1));
                set.add(map.get(temp).val);
            }
        }
        return list;
    }
}