class Solution {
    public int maxRepeating(String sequence, String word) {
        int count = 0;
        StringBuilder str = new StringBuilder(word);
        while(true){
            if(sequence.contains(str.toString())){
                count++;
                str.append(word);
            }
            else return count;
        }
    }
}