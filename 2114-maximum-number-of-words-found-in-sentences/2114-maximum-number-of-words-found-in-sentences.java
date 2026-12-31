class Solution {
    public int mostWordsFound(String[] sentences) {
        int max_ele = 0;
        for(int i=0;i<sentences.length;i++){
            String str = sentences[i];
            String[] arr = str.split(" ");
            if(max_ele<arr.length) max_ele = arr.length;
        }
        return max_ele;
    }
}