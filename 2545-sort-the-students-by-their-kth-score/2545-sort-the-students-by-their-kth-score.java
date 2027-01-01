class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}
class Solution {
    public int[][] sortTheStudents(int[][] score, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.first,a.first));
        for(int i=0;i<score.length;i++){
            pq.offer(new Pair(score[i][k],i));
        }
        int[][] result = new int[score.length][score[0].length];
        for(int i=0;i<score.length;i++){
            for(int j=0;j<score[i].length;j++){
                result[i][j] = score[i][j];
            }
        }
        List<Integer> list = new ArrayList<>();
        while(pq.size()>0){
            int index = pq.peek().second;
            list.add(index);
            pq.poll();
        }
            for(int i=0;i<score.length;i++){
                for(int j=0;j<score[i].length;j++){
                    result[i][j] = score[list.get(i)][j];
                }
            }
        return result;
    }
}