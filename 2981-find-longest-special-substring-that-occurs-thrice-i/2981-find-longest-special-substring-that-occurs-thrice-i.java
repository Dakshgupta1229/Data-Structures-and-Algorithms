class Solution {
    public int maximumLength(String s) {
        Map<String,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            String str = "";
            Set<Character> set = new HashSet<>();
            for(int j=i;j<s.length();j++){
                set.add(s.charAt(j));
                if(set.size()==0 || set.size()==1){
                    str = str + s.charAt(j);
                    if(!map.containsKey(str)) map.put(str,1);
                    else map.put(str,map.get(str)+1);
                }
                else break;
            }
        }
        int len = -1;
        for(String str:map.keySet()){
            System.out.println(str+" "+map.get(str));
            int freq = map.get(str);
            if(freq>=3 && len<str.length()){
                len = str.length();
            }
        }
        return len;
    }
}