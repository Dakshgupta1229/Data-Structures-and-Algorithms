class Pair{
    int first;
    int second;
    int third;
    Pair(int first,int second,int third){
        this.first = first;
        this.second = second;
        this.third = third;
    }
}

class Solution {
    public int minimumEffortPath(int[][] heights) {
        int[][] distance = new int[heights.length][heights[0].length];
        for(int i=0;i<distance.length;i++){
            for(int j=0;j<distance[i].length;j++){
                distance[i][j] = Integer.MAX_VALUE;
            }
        }
        distance[0][0] = 0;
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.first,b.first));
        pq.offer(new Pair(0,0,0));
        while(pq.size()>0){
            int diff = pq.peek().first;
            int row = pq.peek().second;
            int col = pq.peek().third;
            pq.poll();
            int[] delrow = {0,-1,0,1};
            int[] delcol = {-1,0,1,0};
            for(int i=0;i<delrow.length;i++){
                int new_row = delrow[i] + row;
                int new_col = delcol[i] + col;
                if(new_row>=0 && new_row<heights.length && new_col>=0 && new_col<heights[0].length){
                    int new_effort = Math.max(Math.abs(heights[new_row][new_col] - heights[row][col]),diff);
                    if(distance[new_row][new_col]>new_effort){
                        distance[new_row][new_col] = new_effort;
                        pq.offer(new Pair(new_effort,new_row,new_col));
                    }
                }
            }
        }
        return distance[heights.length-1][heights[0].length-1];
    }
}