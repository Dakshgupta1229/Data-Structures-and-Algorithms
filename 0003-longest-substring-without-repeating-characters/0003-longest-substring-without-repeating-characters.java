class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> map = new HashMap<>();
        int max_len = 0;
        int i=0;
        int j=0;
        while(j<s.length()){
            char ch = s.charAt(j);
            if(!map.containsKey(ch)) map.put(ch,j);
            else{
                if(max_len<(j-i)) max_len = j-i;
                if(i<map.get(ch)+1){
                    i = map.get(ch) + 1;
                }
                map.put(ch,j);
            }
            j++;
        }
        if(max_len<(j-i)) max_len = j-i;
        return max_len;
    }
}