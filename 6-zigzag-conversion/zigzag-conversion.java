class Solution {
    public String convert(String s, int num) {
        if(num==1 || num>=s.length())return s;
        StringBuilder[] row=new StringBuilder[num];
        for(int i=0 ; i<num; i++){
            row[i]=new StringBuilder();
        }
        int idx=0 ; int d=1;
        for(char c:s.toCharArray()){
            row[idx].append(c);
            if(idx==0){
                d=1;
            }
            else if(idx==num-1){
                d=-1;
            }
            idx+=d;
        }
        StringBuilder res=new StringBuilder();
        for(StringBuilder c:row){
            res.append(c);
        }
        return new String(res);

    }
}