class Solution {
    public int lengthOfLongestSubstring(String name) {
       int l=0;
       int max=0;
       HashMap<Character,Integer>map=new HashMap<>();
       for(int r=0 ; r<name.length(); r++){
        char cur=name.charAt(r);
        map.put(cur,map.getOrDefault(cur,0)+1);
        while(map.get(cur)>1){
            char left=name.charAt(l);
            map.put(left,map.get(left)-1);
            if(map.get(left)==0){
  map.remove(left);
            }
            l++;
        }max=Math.max(max,r-l+1);
       }
        return max;
        
    
 }
}