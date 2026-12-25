class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);
        int i=0;
        int j=skill.length-1;
        int sum = skill[i] + skill[j];
        long result = 0;
        result = result + (long)(skill[i]) * (long)(skill[j]);
        i++;
        j--;
        while(i<j){
            int sm = skill[i] + skill[j];
            result = result + (long)(skill[i]) * (long)(skill[j]);
            if(sm!=sum) return -1;
            i++;
            j--;
        }
        return result;
    }
}