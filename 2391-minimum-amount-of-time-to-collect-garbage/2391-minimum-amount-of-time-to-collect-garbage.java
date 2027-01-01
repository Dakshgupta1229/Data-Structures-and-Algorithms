class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int sum = 0;
        int index1 = -1;
        int index2 = -1;
        int index3 = -1;
        for(int i=0;i<garbage.length;i++){
            String str = garbage[i];
            if(str.contains("G")) index1 = i;
            if(str.contains("P")) index2 = i;
            if(str.contains("M")) index3 = i;
        }
        for(int i=0;i<=index1;i++){
            String str = garbage[i];
            for(int j=0;j<str.length();j++){
                char ch = str.charAt(j);
                if(ch=='G') sum++;
            }
            if(i!=0) sum = sum + travel[i-1];
        }

        for(int i=0;i<=index2;i++){
            String str = garbage[i];
            for(int j=0;j<str.length();j++){
                char ch = str.charAt(j);
                if(ch=='P') sum++;
            }
            if(i!=0) sum = sum + travel[i-1];
        }
        for(int i=0;i<=index3;i++){
            String str = garbage[i];
            for(int j=0;j<str.length();j++){
                char ch = str.charAt(j);
                if(ch=='M') sum++;
            }
            if(i!=0) sum = sum + travel[i-1];
        }
        
        return sum;
    }
}