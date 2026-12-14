class Solution {
    public boolean backspaceCompare(String s, String t) {
        String a="";
        String b="";
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='#')
            {
                if(a.length()>0)a=a.substring(0,a.length()-1);
            }
            else a+=s.charAt(i);
        }
        for(int i=0;i<t.length();i++)
        {
            if(t.charAt(i)=='#')
            {
                if(b.length()>0)b=b.substring(0,b.length()-1);
            }
            else b+=t.charAt(i);
        }
        // System.out.println(a+"   "+b);
        if(a.length()!=b.length())return false;
        else
        {
            for(int i=0;i<a.length();i++)
            {
                if(a.charAt(i)!=b.charAt(i))return false;
            }
        }
        
        return true;
    }
}