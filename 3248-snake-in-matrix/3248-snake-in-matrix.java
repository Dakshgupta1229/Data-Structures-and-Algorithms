class Solution {
    public int finalPositionOfSnake(int n, List<String> commands) {
        int[][] result = new int[n][n];
        int index = 0;
        for(int i=0;i<result.length;i++){
            for(int j=0;j<result[i].length;j++){
                result[i][j] = index;
                index++;
            }
        }
        int row = 0;
        int column = 0;
        for(int i=0;i<commands.size();i++){
            String str = commands.get(i);
            if(str.equals("RIGHT")){
                column++;
            }
            else if(str.equals("UP")){
                row--;
            }
            else if(str.equals("DOWN")){
                row++;
            }
            else{
                column--;
            }
        }
        return result[row][column];
    }
}