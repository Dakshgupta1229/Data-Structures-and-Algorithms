class Solution {
    public boolean search(int[] nums, int target) {
        if(nums.length==1){
            if(nums[0]==target) return true;
            return false;
        }
        if(nums.length==2){
            if(nums[0]==target) return true;
            else if(nums[1]==target) return true;
            return false;
        }
        int low = 0;
        int high = nums.length-1;
        int pivot_idx = -1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(mid==0) low = mid + 1;
            else if(mid==nums.length-1) high = mid - 1;
            else if(nums[mid]==target || nums[low]==target || nums[high]==target) return true;
            else if(nums[mid]==nums[low] && nums[mid]==nums[high]){
                low++;
                high--;
            }
            else if(nums[mid]>nums[mid-1] && nums[mid]>nums[mid+1]){
                pivot_idx = mid;
                break;
            }
            else if(nums[mid]<nums[mid-1] && nums[mid]<nums[mid+1]){
                pivot_idx = mid - 1;
                break;
            }
            else if(nums[mid]>=nums[0]) low = mid + 1;
            else high = mid - 1;
        }
        if(pivot_idx==-1){
            low = 0;
            high = nums.length-1;
            while(low<=high){
                int mid = low + (high-low)/2;
                if(nums[mid]==target) return true;
                else if(nums[mid]>target) high = mid - 1;
                else low = mid + 1;
            }
            return false;
        }
        else{
            low = 0;
            high = pivot_idx;
            while(low<=high){
                int mid = low + (high-low)/2;
                if(nums[mid]==target) return true;
                else if(nums[mid]>target) high = mid - 1;
                else low = mid + 1;
            }
            low = pivot_idx+1;
            high = nums.length - 1;
            while(low<=high){
                int mid = low + (high-low)/2;
                if(nums[mid]==target) return true;
                else if(nums[mid]>target) high = mid - 1;
                else low = mid + 1;
            }
        }
        return false;
    }
}