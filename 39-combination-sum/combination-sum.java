class Solution {
    public List<List<Integer>> combinationSum(int[] cand, int tar) {
        List<List<Integer>>res=new ArrayList<>();//these will be the output list in the form[[]]
        back(res,new ArrayList<>(), cand , tar,0);//calling the method with the new list , array ,target 
        //and the 0 will the point that will start at the same number so same index unlimited times..
        return res;

    }
    public void back(List<List<Integer>>res , List<Integer>cur , int[]cand , int remain,int start){
        if(remain==0){//here the remain is the target ..for 1st the target is 7
        //7-cand[i]==0 ..for this condition the element adds to the cur list.
            res.add(new ArrayList<>(cur));
        }
        if(remain<0)return;//if the remain is < 0 there will be need to reomve the element
        for(int i=start; i<cand.length ;i++){
            cur.add(cand[i]);//this is adding element to the list cur
            back(res, cur,cand,remain-cand[i],i);//backtracking to make with same index so i //
            cur.remove(cur.size()-1);//removing the last element
        }
    }
}