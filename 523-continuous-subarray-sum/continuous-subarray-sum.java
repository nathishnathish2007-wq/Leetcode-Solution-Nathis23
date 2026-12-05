class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int sum=0;
        int pref[]=new int[nums.length];
        pref[0]=nums[0];
        for(int i=1 ; i<nums.length ; i++){
            pref[i]=pref[i-1]+nums[i];
        }
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,-1);
        for(int i=0 ; i<nums.length ; i++){
            int rem=pref[i]%k;
            if(map.containsKey(rem)){
                if(i-map.get(rem)>1)return true;
            }
            else map.put(rem,i);
        }
        return false;
    }
}