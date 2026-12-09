class Solution {
    public int lengthOfLongestSubstring(String s) {
       int i=0,j=0,max=0;
       String x="";
       while(j<s.length())
       {
        if(x.contains(""+s.charAt(j)))
        {
            i++;
            x=x.substring(1,x.length());
        }
        else
        {
             x+=s.charAt(j);
             j++;
        }
        max=Math.max(x.length(),max);
       } 
       return max;
    }
}