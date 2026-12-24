class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0;i<image.length;i++){
            int i1=0;
            int j1=image[i].length-1;
            while(i1<j1){
                int temp = image[i][i1];
                image[i][i1] = image[i][j1];
                image[i][j1] = temp;
                if(image[i][i1]==0) image[i][i1] = 1;
                else image[i][i1] = 0;
                if(image[i][j1]==0) image[i][j1] = 1;
                else image[i][j1] = 0;
                i1++;
                j1--;
            }
            if(i1==j1){
                if(image[i][i1]==0) image[i][i1] = 1;
                else image[i][i1] = 0;
            }
        }
        return image;
    }
}