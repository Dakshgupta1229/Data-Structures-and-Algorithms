class Solution {
    public int titleToNumber(String columnTitle) {
        int sum = 0;
        int idx = 0;
        for(int i=columnTitle.length()-1;i>=0;i--){
            char ch = columnTitle.charAt(i);
            int ele = (int)Math.pow(26,idx) * ((int)(ch) - 64);
            sum = sum + ele;
            idx++;
        }
        return sum;
    }
}