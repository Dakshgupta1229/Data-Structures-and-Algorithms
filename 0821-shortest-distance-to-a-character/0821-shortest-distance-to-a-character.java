class Solution {
    public int[] shortestToChar(String s, char c) {
        Set<Integer> set = new HashSet<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==c) set.add(i);
        }
        for(int i=0;i<s.length();i++){
            int min_val = Integer.MAX_VALUE;
            for(Integer p:set){
                if(min_val>Math.abs(i-p)) min_val = Math.abs(i-p);
            }
            list.add(min_val);
        }
        int[] result = new int[list.size()];
        for(int i=0;i<list.size();i++){
            result[i] = list.get(i);
        }
        return result;
    }
}