class Solution {
    public int[] plusOne(int[] d) {
      int n=d.length;
      for(int i=n-1 ; i>=0  ; i--){
        if(d[i]+1!=10){
            d[i]+=1;
            return d;
        }
        d[i]=0;
      }
      int new1[]=new int[n+1];
      new1[0]=1;
      return new1;
    }
}