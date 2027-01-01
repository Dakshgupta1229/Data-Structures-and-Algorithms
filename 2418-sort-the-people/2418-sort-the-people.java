class Pair{
    int first;
    String second;
    Pair(int first,String second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.first,a.first));
        for(int i=0;i<names.length;i++){
            pq.offer(new Pair(heights[i],names[i]));
        }
        String[] result = new String[names.length];
        int index = 0;
        while(pq.size()>0){
            result[index] = pq.peek().second;
            pq.poll();
            index++;
        }
        return result;
    }
}