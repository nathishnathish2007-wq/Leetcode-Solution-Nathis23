class Solution {
    public int lengthOfLongestSubstring(String name) {
      int left=0;
      int max=0;
      HashSet<Character>set=new HashSet<>();
      for(int i=0 ; i<name.length() ; i++){
        char ch=name.charAt(i);
        while(set.contains(ch)){
            char ch2=name.charAt(left);
           set.remove(ch2);
           left++;
        }
        set.add(ch);
        max=Math.max(max,i-left+1);

      }return max;
 }
}