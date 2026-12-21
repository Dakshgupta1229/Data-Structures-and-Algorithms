class Solution {
    public String licenseKeyFormatting(String s, int k) {
        StringBuilder result = new StringBuilder();
        int count = 0;
        for(int i=s.length()-1;i>=0;i--){
            char ch = s.charAt(i);
            if(ch=='-') continue;
            if(ch>=97 && ch<=122){
                result.append((char)((int)ch-32));
                count++;
            }
            else{
                count++;
                result.append(ch);
            }
            if(count%k==0 && i!=0) result.append('-');
        }
        result.reverse();
        if(result.length()>0 && result.charAt(0)=='-') result.deleteCharAt(0);
        return result.toString();
    }
}