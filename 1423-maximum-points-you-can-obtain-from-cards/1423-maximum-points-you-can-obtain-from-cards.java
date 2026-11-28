class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int max_ele = Integer.MIN_VALUE;
        int sum = 0;
        for(int i=0;i<k;i++){
            sum = sum + cardPoints[i];
        }
        if(max_ele<sum) max_ele = sum;
        int index = cardPoints.length-1;
        for(int i=k-1;i>=0;i--){
            sum = sum - cardPoints[i];
            sum = sum + cardPoints[index];
            index--;
            if(max_ele<sum) max_ele = sum;
        }
        return max_ele;
    }
}