class Pair{
    String first;
    int second;
    Pair(String first,int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>();
        for(int i=0;i<wordList.size();i++){
            String str = wordList.get(i);
            set.add(str);
        }
        Queue<Pair> q = new LinkedList<>();
        if(set.contains(beginWord)) set.remove(beginWord);
        q.offer(new Pair(beginWord,1));
        while(q.size()>0){
            String str = q.peek().first;
            int dist = q.peek().second;
            q.poll();
            for(int i=0;i<str.length();i++){
                for(int j=0;j<26;j++){
                    char ch = (char)(j+97);
                    StringBuilder ss = new StringBuilder(str);
                    ss.setCharAt(i,ch);
                    String ss2 = ss.toString();
                    if(set.contains(ss2)){
                        if(ss2.equals(endWord)) return dist+1;
                        q.offer(new Pair(ss2,dist+1));
                        set.remove(ss2);
                    }
                }
            }
        }
        return 0;
    }
}