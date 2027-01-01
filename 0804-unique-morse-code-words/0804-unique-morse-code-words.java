class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        Set<String> set = new HashSet<>();
        for(int i=0;i<words.length;i++){
            String str = words[i];
            StringBuilder result = new StringBuilder();
            for(int j=0;j<str.length();j++){
                int index = (int)(str.charAt(j)-97);
                if(index==0) result.append(".-");
                else if(index==1) result.append("-...");
                else if(index==2) result.append("-.-.");
                else if(index==3) result.append("-..");
                else if(index==4) result.append(".");
                else if(index==5) result.append("..-.");
                else if(index==6) result.append("--.");
                else if(index==7) result.append("....");
                else if(index==8) result.append("..");
                else if(index==9) result.append(".---");
                else if(index==10) result.append("-.-");
                else if(index==11) result.append(".-..");
                else if(index==12) result.append("--");
                else if(index==13) result.append("-.");
                else if(index==14) result.append("---");
                else if(index==15) result.append(".--.");
                else if(index==16) result.append("--.-");
                else if(index==17) result.append(".-.");
                else if(index==18) result.append("...");
                else if(index==19) result.append("-");
                else if(index==20) result.append("..-");
                else if(index==21) result.append("...-");
                else if(index==22) result.append(".--");
                else if(index==23) result.append("-..-");
                else if(index==24) result.append("-.--");
                else if(index==25) result.append("--..");
            }
            set.add(result.toString());
        }
        return set.size();
    }
}