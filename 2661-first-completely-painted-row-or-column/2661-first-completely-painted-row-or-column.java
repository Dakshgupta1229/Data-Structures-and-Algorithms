class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public int firstCompleteIndex(int[] arr, int[][] mat) {
        int[] row = new int[mat.length];
        int[] col = new int[mat[0].length];
        Map<Integer,Pair> map = new HashMap<>();
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[i].length;j++){
                map.put(mat[i][j],new Pair(i,j));
            }
        }
        for(int i=0;i<arr.length;i++){
            int ele = arr[i];
            Pair p = map.get(ele);
            int r = p.first;
            int c = p.second;
            System.out.println(ele+" "+r+" "+c);
            row[r]++;
            col[c]++;
            if(col[c]==mat.length) return i;
            if(row[r]==mat[0].length) return i;
        }
        return -1;

    }
}