class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        int i=0;
        int j=0;
        while(i<firstList.length && j<secondList.length){
            int first = Math.max(firstList[i][0],secondList[j][0]);
            int second = Math.min(firstList[i][1],secondList[j][1]);
            if(first<=second){
                list.add(new ArrayList<>());
                list.get(list.size()-1).add(first);
                list.get(list.size()-1).add(second);
            }
            if(firstList[i][1]<secondList[j][1]) i++;
            else j++;
        }
        int[][] result = new int[list.size()][2];
        for(int k=0;k<list.size();k++){
            result[k][0] = list.get(k).get(0);
            result[k][1] = list.get(k).get(1);
        }
        return result;
    }
}