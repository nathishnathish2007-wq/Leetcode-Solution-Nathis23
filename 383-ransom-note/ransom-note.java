class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int l[]=new int[26];
        for(char c:magazine.toCharArray())l[c-'a']++;
        for(char c:ransomNote.toCharArray()){
            l[c-'a']--;
            if(l[c-'a']==-1)return false;}
return true;
    }
}