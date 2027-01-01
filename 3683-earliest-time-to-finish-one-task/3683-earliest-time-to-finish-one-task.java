class Solution {
    public int earliestTime(int[][] tasks) {
        int min_value = Integer.MAX_VALUE;
        for(int i=0;i<tasks.length;i++){
            int first = tasks[i][0];
            int second = tasks[i][1];
            if(min_value>first+second) min_value = first + second;
        }
        return min_value;
    }
}