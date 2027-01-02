class Solution {
    public int secondHighest(String s) {
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if((int)ch>=48 && (int)ch<=57) set.add((int)(ch-48));
        }
        List<Integer> list = new ArrayList<>();
        for(Integer p:set){
            list.add(p);
        }
        if(list.size()<=1) return -1;
        Collections.sort(list);
        Collections.reverse(list);
        return list.get(1);
    }
}