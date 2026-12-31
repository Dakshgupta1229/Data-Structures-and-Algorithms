class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max_val = Integer.MIN_VALUE;
        for(int i=0;i<candies.length;i++){
            if(max_val<candies[i]) max_val = candies[i];
        }
        List<Boolean> list = new ArrayList<>();
        for(int i=0;i<candies.length;i++){
            int ele = candies[i] + extraCandies;
            if(ele>=max_val) list.add(true);
            else list.add(false);
        }
        return list;
    }
}