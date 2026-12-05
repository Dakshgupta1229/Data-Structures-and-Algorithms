class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> list = new ArrayList<>();
        for(int i=0;i<words.length;i++){
            String str1 = words[i];
            if(str1.length()==pattern.length()){
                int[] arr = new int[256];
                Arrays.fill(arr,1000);
                boolean flag = true;
                for(int j=0;j<str1.length();j++){
                    char ch1 = str1.charAt(j);
                    char ch2 = pattern.charAt(j);
                    int diff = (int)ch1 - (int)ch2;
                    int ascii = (int)ch1;
                    if(arr[ascii]==1000) arr[ascii] = diff;
                    else if(arr[ascii]==diff) continue;
                    else flag = false;
                }
                int[] arr2 = new int[256];
                Arrays.fill(arr2,1000);
                if(flag==true){
                    for(int k=0;k<pattern.length();k++){
                        char ch1 = pattern.charAt(k);
                        char ch2 = str1.charAt(k);
                        int diff = (int)ch1 - (int)ch2;
                        int ascii = (int)ch1;
                        if(arr2[ascii]==1000) arr2[ascii] = diff;
                        else if(arr2[ascii]==diff) continue;
                        else flag = false;
                    }
                }
                if(flag==true) list.add(str1);
            }
        }
        return list;
    }
}