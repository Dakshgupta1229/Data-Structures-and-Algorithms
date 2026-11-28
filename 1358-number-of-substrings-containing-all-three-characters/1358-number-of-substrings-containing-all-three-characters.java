class Solution {
    public int numberOfSubstrings(String s) {
        int i=0;
        int j=0;
        int count = 0;
        int count_a = 0;
        int count_b = 0;
        int count_c = 0;
        while(j<s.length()){
            char ch = s.charAt(j);
            if(ch=='a') count_a++;
            if(ch=='b') count_b++;
            if(ch=='c') count_c++;
            while(count_a>=1 && count_b>=1 && count_c>=1){
                count = count + (s.length() - j);
                char ch1 = s.charAt(i);
                if(ch1=='a') count_a--;
                if(ch1=='b') count_b--;
                if(ch1=='c') count_c--;
                i++;
            }
            j++;
        }
        return count;

    }
}