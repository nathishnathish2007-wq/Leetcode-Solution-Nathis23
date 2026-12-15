class Solution {
    public List<List<Integer>> combinationSum(int[] cand, int tar) {
        List<List<Integer>>res=new ArrayList<>();
        back(res,new ArrayList<>(), cand , tar,0);
        return res;

    }
    public void back(List<List<Integer>>res , List<Integer>cur , int[]cand , int remain,int start){
        if(remain==0){
            res.add(new ArrayList<>(cur));
        }
        if(remain<0)return;
        for(int i=start; i<cand.length ;i++){
            cur.add(cand[i]);
            back(res, cur,cand,remain-cand[i],i);
            cur.remove(cur.size()-1);
        }
    }
}