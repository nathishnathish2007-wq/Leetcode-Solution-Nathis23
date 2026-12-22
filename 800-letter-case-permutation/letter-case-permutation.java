class Solution {
    public List<String> letterCasePermutation(String s) {
        
       List<String>res=new ArrayList<>();
       char[]arr=s.toCharArray();
       dfs(arr,0,res);
       return res;

    }
    public void dfs(char[]arr,int index,List<String>res){
        if(index==arr.length){
            res.add(new String(arr));
            return;
        }
        if(Character.isLetter(arr[index])){
            arr[index]=Character.toLowerCase(arr[index]);
            dfs(arr,index+1,res);

            arr[index]=Character.toUpperCase(arr[index]);
            dfs(arr,index+1,res);
        }
        else{
            dfs(arr,index+1,res);
        }
    }
}
