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
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> {
            if(a.first==b.first) return Integer.compare(a.second,b.second);
            return Integer.compare(a.first,b.first);
        });
        pq.offer(new Pair(0,0,0));
        while(pq.size()>0){
            int dist = pq.peek().first;
            int row = pq.peek().second;
            int col = pq.peek().third;
            pq.poll();
            int[] delrow = {0,-1,0,1};
            int[] delcol = {-1,0,1,0};
            for(int i=0;i<delrow.length;i++){
                int newrow = row + delrow[i];
                int newcol = col + delcol[i];
                if(newrow>=0 && newrow<heights.length && newcol>=0 && newcol<heights[0].length && ((distance[newrow][newcol]==Integer.MAX_VALUE) || distance[newrow][newcol]>Math.max(dist,Math.abs(heights[row][col] - heights[newrow][newcol])) )){
                    distance[newrow][newcol] = Math.max(dist,Math.abs(heights[newrow][newcol] - heights[row][col]));
                    pq.offer(new Pair(distance[newrow][newcol],newrow,newcol));
                }
            }
        }
        return distance[heights.length-1][heights[0].length-1];
    }
}