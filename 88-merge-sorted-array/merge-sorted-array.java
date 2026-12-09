class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int len=m+n;
        int res[]=new int[len];

        int j=0;
        for(int i=0 ; i<m; i++){
            res[j++]=nums1[i];
        }
        for(int i=0 ; i<n  ; i++){
            res[j++]=nums2[i];
        }
        for(int i=0 ; i<len ; i++){
            nums1[i]=res[i];
        }
        Arrays.sort(nums1);
  System.out.println(Arrays.toString(nums1));
    }
}