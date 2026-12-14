class Solution {
    public String customSortString(String or, String s) {
        String x="";
        for(int i=0;i<or.length();i++)
        {
            for(int j=0;j<s.length();j++)
            {
                if(or.charAt(i)==s.charAt(j))x+=or.charAt(i);
            }
            s=s.replace(""+or.charAt(i),"");
        }
        x+=s;
        return x;
    }
    
}