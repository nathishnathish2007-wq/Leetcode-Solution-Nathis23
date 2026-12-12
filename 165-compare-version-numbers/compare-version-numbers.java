class Solution {
    public int compareVersion(String v1, String v2) {
    String d1[]=v1.split("\\.");
    String d2[]=v2.split("\\.");
    int len=Math.max(v1.length(),v2.length());
    for(int i=0 ; i<len ; i++){
        int n1=i<d1.length ? Integer.parseInt(d1[i]):0;
         int n2=i<d2.length ? Integer.parseInt(d2[i]):0;
         if(n1<n2)return -1;
         if(n1>n2)return 1;
    }
    return 0;
    }
}