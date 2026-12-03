class Solution {
    public void sortColors(int[] arr) {
        int n = arr.length;
        
       
        for (int i = 0; i < n - 1; i++) {
            int l = 0; 
            int r = l + 1;
            
            while (l < n - 1 - i) { 
                if (arr[l] > arr[r]) {
                    int temp = arr[l];
                    arr[l] = arr[r];
                    arr[r] = temp;
                }
                l++;
                r++;
            }
        }
    }
}
