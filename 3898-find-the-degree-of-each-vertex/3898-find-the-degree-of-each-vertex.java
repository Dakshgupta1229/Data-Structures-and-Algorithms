class Solution {
    public int[] findDegrees(int[][] matrix) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<matrix.length;i++) adj.add(new ArrayList<>());
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                if(matrix[i][j]==1){
                    adj.get(i).add(j);
                }
            }
        }
        int[] result = new int[matrix.length];
        for(int i=0;i<adj.size();i++){
            result[i] = adj.get(i).size();
        }
        return result;
    }
}