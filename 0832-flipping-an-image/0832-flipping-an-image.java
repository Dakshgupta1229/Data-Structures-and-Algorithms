class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0;i<image.length;i++){
            int i1 = 0;
            int j1 = image[0].length-1;
            while(i1<j1){
                int temp = image[i][i1];
                image[i][i1] = image[i][j1];
                image[i][j1] = temp;
                i1++;
                j1--;
            }
            for(int j=0;j<image[0].length;j++){
                if(image[i][j]==0) image[i][j] = 1;
                else image[i][j] = 0;
            }
        }
        return image;
    }
}