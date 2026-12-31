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
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        int[] distance = new int[n];
        Arrays.fill(distance,Integer.MAX_VALUE);
        distance[src] = 0;
        for(int i=0;i<flights.length;i++){
            int u = flights[i][0];
            int v = flights[i][1];
            int weight = flights[i][2];
            ArrayList<Integer> list2 = new ArrayList<>();
            list2.add(v);
            list2.add(weight);
            adj.get(u).add(list2);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.first,b.first));
        pq.offer(new Pair(0,src,0));
        while(pq.size()>0){
            int stop = pq.peek().first;
            int node = pq.peek().second;
            int dist = pq.peek().third;
            if(dist==Integer.MAX_VALUE) continue;
            pq.poll();
            ArrayList<ArrayList<Integer>> list = adj.get(node);
            for(int i=0;i<list.size();i++){
                int node2 = list.get(i).get(0);
                int dist2 = list.get(i).get(1);
                if(distance[node2]>dist+dist2 && stop<(k+1)){
                    distance[node2] = dist + dist2;
                    pq.offer(new Pair(stop+1,node2,dist+dist2));
                }
            }
        }
        if(distance[dst]==Integer.MAX_VALUE) return -1;
        return distance[dst];
    }
}