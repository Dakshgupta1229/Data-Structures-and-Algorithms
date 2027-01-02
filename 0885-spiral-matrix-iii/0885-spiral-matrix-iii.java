class Solution {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int[][] result = new int[rows*cols][2];
        int index = 0;
        result[index][0] = rStart;
        result[index][1] = cStart;
        int step = 0;
        int[] row = {0,1,0,-1};
        int[] col = {1,0,-1,0};
        while(index<rows*cols){
            step++;
            for(int i=0;i<row.length;i++){
                if(i==2) step++;
                for(int j=0;j<step;j++){
                    rStart = rStart + row[i];
                    cStart = cStart + col[i];
                    if(rStart>=0 && rStart<rows && cStart>=0 && cStart<cols){
                        index++;
                        if(index==rows*cols) break;
                        result[index][0] = rStart;
                        result[index][1] = cStart;
                    }
                }
            }
            if(index==((rows*cols)-1)) break;
        }
        return result;
    }
}