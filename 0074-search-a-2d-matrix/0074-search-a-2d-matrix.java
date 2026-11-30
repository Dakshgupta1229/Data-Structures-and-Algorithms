class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int column = matrix[0].length;
        int n = row * column;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            int r = mid/column;
            int c = mid%column;
            if(matrix[r][c]==target) return true;
            else if(matrix[r][c]>target) high = mid - 1;
            else low = mid + 1;
        }
        return false;
    }
}