class Solution {
    public int minSwaps(String s) {
        int count = 0;
        int min_val = Integer.MAX_VALUE;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==']') count--;
            else count++;
            if(min_val>count) min_val = count;
        }
        int result = Math.abs(min_val);
        return (result + 1)/2;
    }
}