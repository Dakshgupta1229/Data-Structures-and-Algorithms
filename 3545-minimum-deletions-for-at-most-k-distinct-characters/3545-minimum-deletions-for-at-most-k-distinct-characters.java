class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!map.containsKey(ch)) map.put(ch,1);
            else map.put(ch,map.get(ch)+1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        if(map.size()<=k) return 0;
        for(Character p:map.keySet()){
            list.add(map.get(p));
        }
        Collections.sort(list);
        int n = map.size();
        int sum = 0;
        int index = 0;
        while(n>k){
            sum = sum + list.get(index);
            index++;
            n--;
        }
        return sum;
    }
}