class Solution {

    int factorial(int num){
        int fact = 1;
        for(int i=2;i<=num;i++) fact = fact * i;
        return fact;
    }

    void next_permutation(List<Integer> list){
        int pivot_idx = -1;
        for(int i=list.size()-2;i>=0;i--){
            if(list.get(i)<list.get(i+1)){
                pivot_idx = i;
                break;
            }
        }
        if(pivot_idx==-1){
            Collections.sort(list);
            return;
        }
        int i1 = pivot_idx+1;
        int j1 = list.size()-1;
        while(i1<j1){
            int temp = list.get(i1);
            list.set(i1,list.get(j1));
            list.set(j1,temp);
            i1++;
            j1--;
        }
        for(int i=pivot_idx+1;i<list.size();i++){
            if(list.get(i)>list.get(pivot_idx)){
                int temp = list.get(i);
                list.set(i,list.get(pivot_idx));
                list.set(pivot_idx,temp);
                break;
            }
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        int n = factorial(nums.length);
        List<Integer> list2 = new ArrayList<>();
        for(int i=0;i<nums.length;i++) list2.add(nums[i]);
        if(list2.size()==1){
            list.add(list2);
            return list;
        }
        for(int i=0;i<n;i++){
            next_permutation(list2);
            list.add(new ArrayList<>(list2));
        }
        return list;
    }
}