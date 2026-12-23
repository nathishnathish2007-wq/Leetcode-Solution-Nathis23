class Solution {
    public String removeOuterParentheses(String s) {
       StringBuilder n=new StringBuilder();
       int l=0;
       for(int i=0 ; i<s.length(); i++){
        if((s.charAt(i)=='(' ? l++ : --l)>0)
        n.append(s.charAt(i));
       }
       return n.toString();
    }
}