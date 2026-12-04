class Solution {
    public int findMirrorException(int[] nums) {
      int n= nums.length;
      HashSet<Integer>set=new HashSet<>();
      for(int num:nums)set.add(num);
      for(int num:set){
        int rev=0  ;int m=num;
        while(m!=0){
            rev=rev*10+m%10;
            m/=10;
        }
        if(!set.contains(rev))return num;
      }return -1;
    }
}