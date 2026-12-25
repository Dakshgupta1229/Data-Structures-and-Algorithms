class Solution {
    public String reverseVowels(String s) {
        List<Character> list = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){
                list.add(ch);
            }
        }
        Collections.reverse(list);
        int index = 0;
        StringBuilder str = new StringBuilder(s);
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){
                str.setCharAt(i,list.get(index));
                index++;
            }
        }
        return str.toString();
    }
}