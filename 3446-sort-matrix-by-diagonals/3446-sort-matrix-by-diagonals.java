class Solution {
    public int[][] sortMatrix(int[][] grid) {
        Map<Integer,List<Integer>> map = new HashMap<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                int diff = i-j;
                map.computeIfAbsent(diff,k -> new ArrayList<>()).add(grid[i][j]);
            }
        }
        for(Integer p:map.keySet()){
            Collections.sort(map.get(p));
            if(p>=0) Collections.reverse(map.get(p));
        }
        for(int i=grid.length-1;i>=0;i--){
            for(int j=grid[i].length-1;j>=0;j--){
                List<Integer> list = map.get(i-j);
                grid[i][j] = list.get(list.size()-1);
                list.remove(list.size()-1);
            }
        }
        return grid;
    }
}