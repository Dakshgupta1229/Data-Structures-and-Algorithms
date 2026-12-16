class Solution {
    public List<Integer> zigzagTraversal(int[][] grid) {
        List<Integer> list = new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        for(int i=0;i<grid.length;i++){
            if(i%2==0){
                for(int j=0;j<grid[0].length;j++){
                    list.add(grid[i][j]);
                }
            }
            else{
                for(int j=grid[0].length-1;j>=0;j--){
                    list.add(grid[i][j]);
                }
            }
        }
        for(int i=0;i<list.size();i++){
            if(i%2==0) result.add(list.get(i));
        }
        return result;
    }
}