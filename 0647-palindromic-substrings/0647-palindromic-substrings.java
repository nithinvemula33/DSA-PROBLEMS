class Solution {
    static boolean check(String s)
    {
        int i=0;
        int j=s.length()-1;
        while(i<j)
        {
            if(s.charAt(i)!=s.charAt(j))return false;
            else {i++;j--;}
        }
        return true;
    }
    public int countSubstrings(String s) {
        int c=0;
        for(int i=0;i<s.length();i++)
        {
            for(int j=i;j<s.length();j++)
            {
                if(check(s.substring(i,j+1)))c++;
            }
        }
        return c;
    }
}