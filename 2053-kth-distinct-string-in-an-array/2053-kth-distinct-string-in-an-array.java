class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            String str = arr[i];
            if(!map.containsKey(str)) map.put(str,1);
            else map.put(str,map.get(str)+1);
        }
        int count = 0;
        for(String p:map.keySet()){
            if(map.get(p)==1){
                count++;
                if(count==k) return p;
            }
        }
        return "";
    }
}