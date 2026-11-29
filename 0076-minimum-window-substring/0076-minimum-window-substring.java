class Solution {
    public String minWindow(String s, String t) {
        Map<Character,Integer> map = new HashMap<>();
        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            if(!map.containsKey(ch)) map.put(ch,1);
            else map.put(ch,map.get(ch)+1);
        }
        int i=0;
        int j=0;
        int count = 0;
        int min_index = -1;
        int max_len = Integer.MAX_VALUE;
        while(j<s.length()){
            char ch = s.charAt(j);
            if(!map.containsKey(ch)) map.put(ch,-1);
            else {
                int freq = map.get(ch);
                if(freq>0){
                    count++;
                }
                map.put(ch,freq-1);
            }
            while(count==t.length() && i<s.length()){
                if(max_len>j-i+1){
                    min_index = i;
                    max_len = j-i+1;
                }
                char ch2 = s.charAt(i);
                int freq = map.get(ch2);
                if(freq>=0) count--;
                map.put(ch2,freq+1);
                i++;
            }
            j++;
        }
        if(min_index==-1) return "";
        String result = "";
        for(i=min_index;i<max_len+min_index;i++){
            result = result + s.charAt(i);
        }
        return result;
    }
}