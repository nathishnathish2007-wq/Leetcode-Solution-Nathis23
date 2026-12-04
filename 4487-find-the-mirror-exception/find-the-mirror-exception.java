class Solution {
    public int findMirrorException(int[] nums) {
      int n= nums.length;
      int f[]=new int[101];
      for(int i:nums)f[i]++;
      for(int i:nums){
        int rev=0; int t=i;
        while(i!=0){
            int d=i%10;
            rev=rev*10+d;
            i/=10;
        }
        if(f[rev]==0)return t;
      }
      
      return -1;
    }
}