class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int f[]=new int[26];
        for(char c:word.toCharArray()){
            f[c-'a']++;
        }
        int score=0;
        for(int i=0; i<chars.length() ; i++){
            char tar=chars.charAt(i);
            int freq=f[tar-'a'];
            score+=Math.min(freq,limits[i]);
        }
        return score;
    }
}
