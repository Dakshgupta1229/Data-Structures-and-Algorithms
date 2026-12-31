class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> {
            if(a.first==b.first) return Integer.compare(a.second,b.second);
            return Integer.compare(a.first,b.first);
        });
        for(int i=0;i<nums.length;i++) pq.offer(new Pair(nums[i],i));
        while(k>0){
            int ele = pq.peek().first * multiplier;
            int index = pq.peek().second;
            pq.poll();
            nums[index] = ele;
            pq.offer(new Pair(nums[index],index));
            k--;
        }
        return nums;
    }
}