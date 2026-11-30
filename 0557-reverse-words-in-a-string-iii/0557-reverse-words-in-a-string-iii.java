class Solution {
    String x="";
    void add(int i,int j,String s)
    {
        while(j<=i)
        {
            x+=s.charAt(i);
            i--;
        }
        x+=" ";
    }
    public String reverseWords(String s) {
        int j=0;
      for(int i=0;i<s.length();i++)
      {
        if(s.charAt(i)==' ')
        {
            add(i-1,j,s);
            j=i+1;
        }
      }
      add(s.length()-1,j,s);

       return x.substring(0,x.length()-1); 
    }
}