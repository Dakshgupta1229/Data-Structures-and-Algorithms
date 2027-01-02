class Solution {
    public int[] minCosts(int[] cost) {
        int[] result = new int[cost.length];
        result[0] = cost[0];
        for(int i=1;i<cost.length;i++){
            result[i] = Math.min(cost[i],result[i-1]);
        }
        return result;
    }
}