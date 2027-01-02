class Solution {
    public int[] sortByBits(int[] arr) {
        Map<Integer,List<Integer>> map = new TreeMap<>();
        for(int i=0;i<arr.length;i++){
            int ele = arr[i];
            int count = 0;
            while(ele!=0){
                if(ele%2==1) count++;
                ele = ele/2;
            }
            map.computeIfAbsent(count,k -> new ArrayList<>()).add(arr[i]);
        }
        int[] result = new int[arr.length];
        int index = 0;
        for(Integer p:map.keySet()){
            Collections.sort(map.get(p));
            List<Integer> list = map.get(p);
            for(int i=0;i<list.size();i++){
                result[index] = list.get(i);
                index++;
            }
        }
        return result;
    }
}