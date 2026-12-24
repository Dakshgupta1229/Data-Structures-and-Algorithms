class Solution {
    public int minimumFlips(int n) {
        String str = "";
        while(n!=0){
            int digit = n%2;
            str = str + Integer.toString(digit);
            n = n/2;
        }
        StringBuilder str2 = new StringBuilder(str);
        str2.reverse();
        String str3 = str2.toString();
        int count = 0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=str3.charAt(i)) count++;
        }
        return count;
    }
}