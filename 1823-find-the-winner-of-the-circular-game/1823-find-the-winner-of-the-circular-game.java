class Solution {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q = new LinkedList<>();
        for(int i=1;i<=n;i++) q.offer(i);
        int count = 0;
        while(q.size()>1){
            count++;
            int ele = q.peek();
            q.poll();
            if(count!=k){
                q.offer(ele);
            }
            else count = 0;
        }
        return q.peek();
    }
}