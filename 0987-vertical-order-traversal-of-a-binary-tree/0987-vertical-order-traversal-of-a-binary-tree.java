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

class Pair{
    TreeNode first;
    int second;
    int third;
    Pair(TreeNode first,int second,int third){
        this.first = first;
        this.second = second;
        this.third = third;
    }
}

class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        TreeMap<Integer,TreeMap<Integer,List<Integer>>> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root,0,0));
        while(q.size()>0){
            TreeNode temp = q.peek().first;
            int ver = q.peek().second;
            int level = q.peek().third;
            q.poll();
            if(!map.containsKey(ver)) map.put(ver,new TreeMap<>());
            if(!map.get(ver).containsKey(level)) map.get(ver).put(level,new ArrayList<>());
            map.get(ver).get(level).add(temp.val);
            if(temp.left!=null){
                q.offer(new Pair(temp.left,ver-1,level+1));
            }
            if(temp.right!=null){
                q.offer(new Pair(temp.right,ver+1,level+1));
            }
        }
        for(Integer p:map.keySet()){
            TreeMap<Integer,List<Integer>> map2 = map.get(p);
            List<Integer> list2 = new ArrayList<>();
            for(Integer p2:map2.keySet()){
                List<Integer> list3 = new ArrayList<>();
                List<Integer> list4 = map2.get(p2);
                for(int i=0;i<list4.size();i++){
                    list3.add(list4.get(i));
                }
                Collections.sort(list3);
                for(int i=0;i<list3.size();i++) list2.add(list3.get(i));
                
            }
            list.add(list2);
        }
        return list;
    }
}