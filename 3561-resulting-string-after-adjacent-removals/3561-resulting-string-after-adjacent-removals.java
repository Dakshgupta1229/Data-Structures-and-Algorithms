class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(st.size()==0) st.push(ch);
            else if(st.size()>=1){
                char ch1 = st.peek();
                int ascii1 = (int)ch;
                int ascii2 = (int)ch1;
                if(Math.abs(ascii1-ascii2)==1 || Math.abs(ascii1-ascii2)==25){
                    st.pop();
                }
                else st.push(ch);
            }
        }
        StringBuilder str = new StringBuilder();
        while(st.size()>0){
            str.append(st.peek());
            st.pop();
        }
        str.reverse();
        return str.toString();
    }
}