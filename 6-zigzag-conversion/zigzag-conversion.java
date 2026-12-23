class Solution {
    public String convert(String s, int num) {
      if(num==1||num>=s.length())return s;
      StringBuilder[]hii=new StringBuilder[num];
      for(int a=0;a<num ; a++){
        hii[a]=new StringBuilder();

      }
      int index=0; int d=1;
      for(char kunji:s.toCharArray()){
        hii[index].append(kunji);
        if(index==0)d=1;
        else if(index==num-1)d=-1;
        index+=d;
      }
      StringBuilder kan=new StringBuilder();
      for(int chan=0 ; chan<num ; chan++){
        kan.append(hii[chan]);
      }
      return new String(kan);

    }
}