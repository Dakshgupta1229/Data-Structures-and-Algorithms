class Solution {
    public int minOperations(int[] nums, int k) {
        int xor_value = 0;
        for(int i=0;i<nums.length;i++){
            xor_value = xor_value ^ nums[i];
        }
        StringBuilder str1 = new StringBuilder();
        StringBuilder str2 = new StringBuilder();
        while(xor_value!=0){
            int digit = xor_value%2;
            str1.append(Integer.toString(digit));
            xor_value = xor_value/2;
        }
        while(k!=0){
            int digit = k%2;
            str2.append(Integer.toString(digit));
            k = k/2;
        }
        while(str1.length()<str2.length()) str1.append("0");
        while(str2.length()<str1.length()) str2.append("0");
        int count = 0;
        for(int i=0;i<str1.length();i++){
            char ch1 = str1.toString().charAt(i);
            char ch2 = str2.toString().charAt(i);
            if(ch1!=ch2) count++;
        }
        return count;
    }
}