class Solution {
    public String reverseOnlyLetters(String s) {
        ArrayList<Character> list = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>=65 && s.charAt(i)<=90) list.add(s.charAt(i));
            else if(s.charAt(i)>=97 && s.charAt(i)<=122) list.add(s.charAt(i));
        }
        Collections.reverse(list);
        StringBuilder str = new StringBuilder(s);
        int index = 0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)>=65 && str.charAt(i)<=90){
                str.setCharAt(i,list.get(index));
                index++;
            }
            else if(str.charAt(i)>=97 && str.charAt(i)<=122){
                str.setCharAt(i,list.get(index));
                index++;
            }
        }
        return str.toString();
    }
}