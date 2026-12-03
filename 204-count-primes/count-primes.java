class Solution {
    public int countPrimes(int n) {
        if(n<=2)return 0;
        int pc=0;
        boolean isp[]=new boolean[n];
        for(int i=2 ; i< n;i++){
            if(!isp[i])pc++;
            if((long)i*i<n){
                for(int j=i*i ; j<n ; j+=i){
                    isp[j]=true;
                }
            }
        }
        return pc;
    }
}