class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>>res=new ArrayList<>();//creating an new list like this [[]]
        back(res,new ArrayList<>(), nums);//calling the function with these parameters
        return res;
    }
    public void back(List<List<Integer>>res , List<Integer>cur , int[]nums){
        if(cur.size()==nums.length){//if the length of the list is 3 then we are adding to the result 
        //in the form of [[]]
            res.add(new ArrayList<>(cur));
            return;
        }
        for(int i=0 ; i<nums.length ; i++){//checking that element is already in it for diff combiination
            if(cur.contains(nums[i])){
            continue;}//if its contains skip that element 
        cur.add(nums[i]);//or else we are adding to the list
        back(res , cur , nums);//again moving to the function for different coombinations 
        cur.remove(cur.size()-1);//by removing one one element from the cur list//
        }
       
    }
}