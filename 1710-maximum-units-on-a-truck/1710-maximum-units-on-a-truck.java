class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a,b) -> Integer.compare(b[1],a[1]));
        int sum = 0;
        for(int i=0;i<boxTypes.length;i++){
            int box = boxTypes[i][0];
            int unit = boxTypes[i][1];
            if(box<=truckSize){
                sum = sum + (box * unit);
                truckSize -= box;
            }
            else{
                sum = sum + (truckSize * unit);
                break;
            }
        }
        return sum;
    }
}