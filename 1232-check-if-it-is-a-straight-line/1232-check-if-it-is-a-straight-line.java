class Solution {
    public boolean checkStraightLine(int[][] coordinates) {
        int x1 = coordinates[0][0];
        int y1 = coordinates[0][1];
        int x2 = coordinates[1][0];
        int y2 = coordinates[1][1];
        int dx = (y2-y1);
        int dy = (x2-x1);
        for(int i=2;i<coordinates.length;i++){
            int x3 = coordinates[i-1][0];
            int y3 = coordinates[i-1][1];
            int x4 = coordinates[i][0];
            int y4 = coordinates[i][1];
            int first = (x4-x3) * dx;
            int second = (y4-y3) * dy;
            if(first!=second) return false;
        }
        return true;
    }
}