class Solution {
    public long getDescentPeriods(int[] prices) {
        long sum = 0;
        int count = 1;
        for(int i=0;i<prices.length-1;i++){
            if(prices[i]-prices[i+1]==1){
                count++;
            }
            else{
                sum = sum + (long)((long)count * ((long)count+1))/(long)2;
                count = 1;
            }
        }
        sum = sum + (long) ((long)count * ((long)count+1))/(long)2;
        return sum;
    }
}