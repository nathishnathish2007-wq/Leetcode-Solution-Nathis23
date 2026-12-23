class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
       int n=tickets.length;
       int sum=0;
       for(int chan=0 ; chan<n ; chan++){
        if(chan<=k)sum+=Math.min(tickets[chan],tickets[k]);
        else{
            sum+=Math.min(tickets[chan],tickets[k]-1);
        }
       }return sum;
    }
}