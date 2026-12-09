class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int e) {
       int max=0;
       for(int num:candies)max=Math.max(max,num);
       List<Boolean>res=new ArrayList<>();
       for(int n:candies){
        if(n+e>=max)res.add(true);
         else{
        res.add(false);
       }
       }
      
       return res;
    }
}