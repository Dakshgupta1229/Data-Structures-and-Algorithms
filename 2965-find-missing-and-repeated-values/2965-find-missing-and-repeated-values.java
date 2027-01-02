class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        Map<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                sum = sum + grid[i][j];
                if(!map.containsKey(grid[i][j])) map.put(grid[i][j],1);
                else map.put(grid[i][j],map.get(grid[i][j])+1);
            }
        }
        int[] result = new int[2];
        for(int i=1;i<=grid.length * grid.length;i++){
            if(!map.containsKey(i)){
                result[1] = i;
                break;
            }
        }
        for(Integer p:map.keySet()){
            if(map.get(p)==2){
                result[0] = p;
            }
        }
        return result;
    }
}