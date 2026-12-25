class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for(int i=0;i<s.length();i++){
            String str = "";
            for(int j=i;j<s.length();j++){
                str = str + s.charAt(j);
                int i1 = 0;
                int j1 = str.length()-1;
                boolean flag = true;
                while(i1<j1){
                    if(str.charAt(i1)!=str.charAt(j1)){
                        flag = false;
                        break;
                    }
                    i1++;
                    j1--;
                }
                if(flag==true) count++;
            }
        }
        return count;
    }
}