class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String>list=new ArrayList<>();
        char[]arr=s.toCharArray();
        dfs(list,0,arr);
      
      return list;
        
    }
    public void dfs(List<String>list , int index,char[]arr){
        if(index==arr.length){
            list.add(new String(arr));
            return ;
        }
        if(Character.isLetter(arr[index])){
            arr[index]=Character.toLowerCase(arr[index]);
            dfs(list,index+1,arr);

            arr[index]=Character.toUpperCase(arr[index]);
            dfs(list,index+1,arr);
            
        }
        else dfs(list,index+1,arr);
    }
}
