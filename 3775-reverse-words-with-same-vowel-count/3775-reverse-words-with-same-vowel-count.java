class Solution {
    public String reverseWords(String s) {
        String[] arr = s.split(" ");
        int count = 0;
        StringBuilder res = new StringBuilder();
        for(int i=0;i<arr.length;i++){
            int cnt = 0;
            String str = arr[i];
            for(int j=0;j<str.length();j++){
                char ch = str.charAt(j);
                if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') cnt++;
            }
            if(i==0) count = cnt;
            if(i!=0 && cnt==count){
                StringBuilder ss = new StringBuilder(str);
                ss.reverse();
                res.append(ss.toString());
                if(i!=arr.length-1) res.append(" ");
            }
            else{
                res.append(str);
                if(i!=arr.length-1) res.append(" ");
            }
        }
        return res.toString();
    }
}