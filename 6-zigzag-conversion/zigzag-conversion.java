class Solution {
    public String convert(String s, int num) {
       if(num==1 || num>=s.length())return s;
       StringBuilder[]res=new StringBuilder[num];
       for(int i=0 ; i<num ; i++){
        res[i]=new StringBuilder();
       }
       int idx=0, d=1;
       for(char c:s.toCharArray()){
        res[idx].append(c);
        if(idx==0){
            d=1;
        }
        else if(idx==num-1){
            d=-1;
        }
        idx+=d;
       }
       StringBuilder op=new StringBuilder();
       for(int i=0 ; i<num ; i++){
        op.append(res[i]);
       }
       return new String(op);

    }
}