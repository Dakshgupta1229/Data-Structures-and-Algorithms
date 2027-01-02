class Solution {
    public int[] countPoints(int[][] points, int[][] queries) {
        int[] result = new int[queries.length];
        for(int i=0;i<queries.length;i++){
            int x = queries[i][0];
            int y = queries[i][1];
            int radius = queries[i][2];
            int count = 0;
            for(int j=0;j<points.length;j++){
                int x1 = points[j][0];
                int y1 = points[j][1];
                int distance = (int)(Math.pow(x-x1,2)) + (int)(Math.pow(y-y1,2));
                if(distance<=(int)(Math.pow(radius,2))) count++;
            }
            result[i] = count;
        }
        return result;
    }
}