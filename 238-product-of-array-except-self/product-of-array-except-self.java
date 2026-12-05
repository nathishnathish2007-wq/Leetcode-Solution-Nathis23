class Solution {
    public int[] productExceptSelf(int[] nums) {
       int n=nums.length;
       int p=1;
       int s=1;
       int res[]=new int[n];
       for(int i=0 ; i<n ; i++){
        res[i]=p;
        p=p*nums[i];
       }
       for(int i=n-1; i>=0 ; i--){
        res[i]=res[i]*s;
        s=s*nums[i];
       }
       return res;
    }
}