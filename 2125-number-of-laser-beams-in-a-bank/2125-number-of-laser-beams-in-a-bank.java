class Solution {
    public int numberOfBeams(String[] bank) {
        List<Integer> list = new ArrayList<>();
        int result = 0;
        for(int i=0;i<bank.length;i++){
            String str = bank[i];
            int count = 0;
            for(int j=0;j<str.length();j++){
                if(str.charAt(j)=='1') count++;
            }
            if(count!=0) list.add(count);
        }
        for(int i=0;i<list.size()-1;i++){
            result = result + (list.get(i) * list.get(i+1));
        }
        return result;
    }
}