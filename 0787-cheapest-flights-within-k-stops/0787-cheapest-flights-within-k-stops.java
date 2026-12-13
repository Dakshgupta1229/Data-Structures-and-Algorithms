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

class Pair2{
    int first;
    int second;
    Pair2(int first,int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<Pair2>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<flights.length;i++){
            int ele1 = flights[i][0];
            int ele2 = flights[i][1];
            int ele3 = flights[i][2];
            adj.get(ele1).add(new Pair2(ele2,ele3));
        }
        int[] distance = new int[n];
        Arrays.fill(distance,Integer.MAX_VALUE);
        distance[src] = 0;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(0,src,distance[src]));
        while(q.size()>0){
            int stop = q.peek().first;
            int ele = q.peek().second;
            int dist = q.peek().third;
            q.poll();
            ArrayList<Pair2> list = adj.get(ele);
            for(int i=0;i<list.size();i++){
                int ele2 = list.get(i).first;
                int dist2 = list.get(i).second;
                if(distance[ele2]>dist+dist2 && stop<=k){
                    distance[ele2] = dist + dist2;
                    q.offer(new Pair(stop+1,ele2,distance[ele2]));
                }
            }
        }
        if(distance[dst]==Integer.MAX_VALUE) return -1;
        return distance[dst];

    }
}