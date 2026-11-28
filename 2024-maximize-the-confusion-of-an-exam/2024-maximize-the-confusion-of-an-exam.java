class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int i=0;
        int j=0;
        Map<Character,Integer> map = new HashMap<>();
        int max_freq = 0;
        int max_length = 0;
        while(j<answerKey.length()){
            char ch = answerKey.charAt(j);
            if(!map.containsKey(ch)) map.put(ch,1);
            else map.put(ch,map.get(ch)+1);
            if(map.containsKey('T')){
                if(max_freq<map.get('T')) max_freq = map.get('T');
            }
            if(map.containsKey('F')){
                if(max_freq<map.get('F')) max_freq = map.get('F');
            }
            if(j-i+1-max_freq<=k){
                if(max_length<j+1-i) max_length = j+1-i;
            }
            while(j-i+1-max_freq>k){
                char ch1 = answerKey.charAt(i);
                int freq = map.get(ch1);
                if(freq==1) map.remove(ch1);
                else map.put(ch1,map.get(ch1)-1);
                if(map.containsKey('T')){
                    if(max_freq<map.get('T')) max_freq = map.get('T');
                }
                if(map.containsKey('F')){
                    if(max_freq<map.get('F')) max_freq = map.get('F');
                }
                i++;
            }
            j++;
        }
        return max_length;
    }
}