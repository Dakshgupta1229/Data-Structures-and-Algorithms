class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> list = new ArrayList<>();
        int[] ascii = new int[26];
        for(int i=0;i<s.length();i++){
            int asc = s.charAt(i) - 97;
            ascii[asc]++;
        }
        Set<Character> set = new HashSet<>();
        int index = 0;
        for(int i=0;i<s.length();i++){
            set.add(s.charAt(i));
            int as = s.charAt(i) - 97;
            ascii[as]--;
            boolean flag = true;
            for(Character p:set){
                int ascii1 = p - 97;
                if(ascii[ascii1]!=0){
                    flag = false;
                    break;
                }
            }
            if(flag==true){
                list.add(i-index+1);
                index = i+1;
            }
        }
        return list;
    }
}