class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
        int i=0;
        int j=0;
        int max_freq = 0;
        int max_length = 0;
        while(j<s.length()){
            char ch = s.charAt(j);
            if(!map.containsKey(ch)) map.put(ch,1);
            else map.put(ch,map.get(ch)+1);
            if(max_freq<map.get(ch)) max_freq = map.get(ch);
            if(j-i+1-max_freq<=k){
                if(max_length<(j-i+1)) max_length = j - i + 1;
            }
            else{
                while(j-i+1-max_freq>k && i<s.length()){
                    char ch1 = s.charAt(i);
                    int freq = map.get(ch1);
                    if(freq==1) map.remove(ch1);
                    else map.put(ch1,freq-1);
                    for(Character p:map.keySet()){
                        if(max_freq<map.get(p)) max_freq = map.get(p);
                    }
                    i++;
                }
            }
            j++;
        }
        return max_length;
    }
}