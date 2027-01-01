class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map = new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(arr[i])) map.put(arr[i],1);
            else map.put(arr[i],map.get(arr[i])+1);
        }
        for(String p:map.keySet()){
            if(k==1 && map.get(p)==1) return p;
            if(map.get(p)==1) k--;
        }
        return "";
    }
}