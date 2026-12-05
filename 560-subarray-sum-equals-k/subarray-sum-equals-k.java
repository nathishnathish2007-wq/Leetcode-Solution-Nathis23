class Solution {
    public int subarraySum(int[] nums, int k) {
        int lsum=0;
        int len=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        for(int num:nums)
        {
            lsum+=num;
            int rem=lsum-k;
            if(map.containsKey(rem))len+=map.get(rem);
         
            map.put(lsum,map.getOrDefault(lsum,0)+1);

        }return len;
    }
}