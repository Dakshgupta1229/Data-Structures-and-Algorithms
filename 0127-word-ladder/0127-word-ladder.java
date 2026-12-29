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
        q.offer(new Pair(beginWord,1));
        while(q.size()>0){
            String str = q.peek().first;
            int dist = q.peek().second;
            q.poll();
            for(int i=0;i<str.length();i++){
                StringBuilder ss = new StringBuilder(str);
                for(int j=0;j<26;j++){
                    ss.setCharAt(i,(char)(97+j));
                    if(set.contains(ss.toString())){
                        if(ss.toString().equals(endWord)) return dist+1;
                        q.offer(new Pair(ss.toString(),dist+1));
                        set.remove(ss.toString());
                    }
                }
            }
        }
        return 0;
    }
}