class Solution {
    public List<String> letterCasePermutation(String s) {
        
       List<String>res=new ArrayList<>();
       res.add("");

       for(char ch:s.toCharArray()){
        int n=res.size();
        for(int i=0 ; i<n ; i++){
            String cur=res.get(i);
            if(Character.isDigit(ch))res.set(i,cur+ch);
            else{
                res.set(i,cur+Character.toLowerCase(ch));
                res.add(cur+Character.toUpperCase(ch));
            }
        }

       }return res;

    }
}
