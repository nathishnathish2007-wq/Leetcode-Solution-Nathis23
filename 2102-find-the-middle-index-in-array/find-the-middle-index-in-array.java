class Solution {
    public int findMiddleIndex(int[] nums) {
        int n=nums.length;
        int ls=0,sum=0;
        for(int num:nums)sum+=num;
        for(int i=0 ; i<n ; i++){
            int rsum=sum-ls-nums[i];
            if(ls==rsum)return i;
            ls+=nums[i];
        }return -1;
    }
}