class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int start = 0;
        int sum = 0;
        for(int i=0;i<requests.length;i++){
            sum = sum + Math.abs(start-requests[i]);
            start = requests[i];
        }
        return sum;
    }
}