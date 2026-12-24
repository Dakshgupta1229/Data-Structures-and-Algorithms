class Solution {
    public String reverseByType(String s) {
        ArrayList<Character> str = new ArrayList<>();
        ArrayList<Character> symbol = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch>=97 && ch<=122){
                str.add(ch);
            }
            else symbol.add(ch);
        }
        Collections.reverse(str);
        Collections.reverse(symbol);
        StringBuilder result = new StringBuilder(s);
        int index1 = 0;
        int index2 = 0;
        for(int i=0;i<result.length();i++){
            char ch = result.charAt(i);
            if(ch>=97 && ch<=122){
                result.setCharAt(i,str.get(index1));
                index1++;
            }
            else{
                result.setCharAt(i,symbol.get(index2));
                index2++;
            }
        }
        return result.toString();
    }
}