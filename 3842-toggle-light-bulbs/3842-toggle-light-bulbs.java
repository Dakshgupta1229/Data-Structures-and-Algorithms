class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new TreeSet<>();
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            int ele = bulbs.get(i);
            if(set.contains(ele)) set.remove(ele);
            else set.add(ele);
        }
        for(Integer p:set){
            list.add(p);
        }
        return list;
    }
}