class Solution {
    public String restoreString(String s, int[] indices) {
        Map<Integer,Character> map = new TreeMap<>();
        for(int i=0;i<indices.length;i++){
            char ch = s.charAt(i);
            map.put(indices[i],ch);
        }
        StringBuilder str = new StringBuilder();
        for(Integer p:map.keySet()){
            str.append(map.get(p));
        }
        return str.toString();
    }
}