class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int letter[]=new int[26];
        for(char ch:magazine.toCharArray())letter[ch-'a']++;
        for(char c:ransomNote.toCharArray()){
            letter[c-'a']--;
            if(letter[c-'a']==-1)return false;}
            return true;
    }
}