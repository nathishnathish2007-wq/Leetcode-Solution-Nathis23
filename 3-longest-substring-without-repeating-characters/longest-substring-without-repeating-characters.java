class Solution {
    public int lengthOfLongestSubstring(String name) {
      int l=0; 
      int r=name.length()-1;
      int max=0;
      HashMap<Character,Integer>map=new HashMap<>();
      for(int i=0 ;i<name.length(); i++){
        char ch=name.charAt(i);
        map.put(ch,map.getOrDefault(ch,0)+1);
        while(map.get(ch)>1){
            char ch2=name.charAt(l);
            map.put(ch2,map.get(ch2)-1);
            if(map.get(ch2)==0)map.remove(ch2);
            l++;
        }
         max=Math.max(max,i-l+1);

      }return max;
    
 }
}