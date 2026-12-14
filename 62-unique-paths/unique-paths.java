class Solution {
    public int uniquePaths(int m, int n) {
        int totalmoves=m-1+n-1;
        int r=Math.min(n-1,m-1);
        long res=1;
        for(int i=1 ; i<=r ; i++){
            res=res*(totalmoves-r+i)/i;
        }
        return (int)res;
    }
}