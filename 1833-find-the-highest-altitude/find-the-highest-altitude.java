class Solution {
    public int largestAltitude(int[] gain) {
        int n=gain.length;
        int pref[]=new int[n+1];
        for(int i=0;i<n; i++){
            pref[i+1]=pref[i]+gain[i];
        }
        int max=0;
        for(int i=0 ; i<pref.length;i++){
            if(pref[i]>max)max=pref[i];
        }return max;
    }
}