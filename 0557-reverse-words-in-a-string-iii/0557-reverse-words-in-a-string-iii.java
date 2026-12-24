class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();
        String[] arr = s.split(" ");
        for(int i=0;i<arr.length;i++){
            StringBuilder str = new StringBuilder(arr[i]);
            str.reverse();
            result.append(str.toString());
            if(i!=arr.length-1) result.append(" ");
        }
        return result.toString();
    }
}