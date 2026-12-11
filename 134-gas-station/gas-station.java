class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
       int g=0; int c=0;
       for(int i=0 ; i<gas.length; i++){
        g+=gas[i];
        c+=cost[i];
       }
       if(g<c)return -1;
       int curgas=0; int start=0;
       for(int i=0 ; i<gas.length ; i++){
        curgas+=gas[i]-cost[i];
        if(curgas<0){
            curgas=0;
            start=i+1;
        }
       }return start;
    }
}