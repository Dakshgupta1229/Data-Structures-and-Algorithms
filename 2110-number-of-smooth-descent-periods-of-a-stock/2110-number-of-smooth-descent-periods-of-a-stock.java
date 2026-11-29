class Solution {
    public long getDescentPeriods(int[] prices) {
        int i=0;
        int j=1;
        long count = 1;
        while(j<prices.length){
            if(prices[j]-prices[j-1]==(-1)){
                count = count + ((long)j - (long)i + (long)1);
            }
            else{
                i = j;
                count++;
            }
            j++;
        }
        return count;
    }
}