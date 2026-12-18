class Solution {
    public int alternatingSubarray(int[] nums) {
        int max_length = -1;
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            ArrayList<Integer> list2 = new ArrayList<>();
            for(int j=i;j<nums.length;j++){
                list2.add(nums[j]);
                list.add(new ArrayList<>(list2));
            }
        }
        for(int i=0;i<list.size();i++){
            ArrayList<Integer> lt = list.get(i);
            if(lt.size()>1){
                boolean flag = true;
                for(int j=1;j<lt.size();j++){
                    int ele1 = lt.get(j);
                    int ele2 = lt.get(j-1);
                    if(ele1-ele2==1 && j%2!=0){
                        continue;
                    }
                    else if(((ele1-ele2)==-1) && j%2==0){
                        continue;
                    }
                    else{
                        flag = false;
                        break;
                    }
                }
                if(flag==true){
                    if(max_length<lt.size()) max_length = lt.size();
                }
            }
        }
        return max_length;
    }
}