class Solution {
    public int maxArea(int[] h) {
       int left=0; int right=h.length-1;
       int res=0;
     
       while(left<=right){
        int w_sum=Math.min(h[left],h[right])*(right-left);
        res=Math.max(res,w_sum);
        if(h[left]>h[right])right--;
        else left++;
       }return res;
    }
}