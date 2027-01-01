class Solution {
    public int maxCoins(int[] piles) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> Integer.compare(b,a));
        for(int i=0;i<piles.length;i++) pq.offer(piles[i]);
        int sum = 0;
        int n = piles.length/3;
        for(int i=0;i<2*n;i++){
            if(i%2!=0){
                sum = sum + pq.peek();
            }
            pq.poll();
        }
        return sum;
    }
}