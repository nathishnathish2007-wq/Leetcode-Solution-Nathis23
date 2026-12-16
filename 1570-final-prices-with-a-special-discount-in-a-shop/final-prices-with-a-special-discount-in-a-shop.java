class Solution {
    public int[] finalPrices(int[] prices) {
        int n=prices.length;
        int ans[]=new int[n];
        ans[n-1]=prices[n-1];
       for(int i=0 ; i<n ; i++){
        for(int j=i+1 ; j<n ; j++){
            ans[i]=prices[i];
            if(prices[i]>=prices[j]){
                ans[i]=prices[i]-prices[j];
                break;
            }
        }
       }return ans;
    }
}