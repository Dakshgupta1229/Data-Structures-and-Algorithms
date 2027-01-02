class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> list = new ArrayList<>();
        for(int i=0;i<l.length;i++){
            int start = l[i];
            int end = r[i];
            List<Integer> list2 = new ArrayList<>();
            for(int j=start;j<=end;j++) list2.add(nums[j]);
            Collections.sort(list2);
            if(list2.size()==1) list.add(true);
            else{
                int diff = list2.get(1) - list2.get(0);
                boolean flag = true;
                for(int k=2;k<list2.size();k++){
                    int diff2 = list2.get(k) - list2.get(k-1);
                    if(diff!=diff2){
                        list.add(false);
                        flag = false;
                        break;
                    }
                }
                if(flag==true) list.add(true);
            }
        }
        return list;
    }
}