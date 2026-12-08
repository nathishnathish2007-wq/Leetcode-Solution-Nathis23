class Solution {
    public int lengthOfLongestSubstring(String name) {
      int left=0;
      int max=0;
      HashMap<Character,Integer>set=new HashMap<>();
      for(int i=0 ; i<name.length() ; i++){
        char ch=name.charAt(i);
        set.put(ch,set.getOrDefault(ch,0)+1);
        while(set.get(ch)>1){
            char ch2=name.charAt(left);
            set.put(ch2,set.get(ch2)-1);
         if(set.get(ch2)==0){
            set.remove(ch2);
              
         }
         
         left++;
        }
    
        max=Math.max(max,i-left+1);

      }return max;
 }
}