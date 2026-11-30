class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int min_value = Integer.MAX_VALUE;
        int max_value = Integer.MIN_VALUE;
        for(int i=0;i<bloomDay.length;i++){
            if(min_value>bloomDay[i]) min_value = bloomDay[i];
            if(max_value<bloomDay[i]) max_value = bloomDay[i];
        }
        int low = min_value;
        int high = max_value;
        int days = Integer.MAX_VALUE;
        while(low<=high){
            int mid = low + (high-low)/2;
            int count = 0;
            int pairs = 0;
            for(int i=0;i<bloomDay.length;i++){
                if(bloomDay[i]<=mid){
                    count++;
                    if(count>=k){
                        pairs++;
                        count = 0;
                    }
                }
                else{
                    count = 0;
                }
            }
            if(pairs>=m){
                if(days>mid) days = mid;
                high = mid - 1;
            }
            else low = mid + 1;
        }
        if(days==Integer.MAX_VALUE) return -1;
        return days;
    }
}