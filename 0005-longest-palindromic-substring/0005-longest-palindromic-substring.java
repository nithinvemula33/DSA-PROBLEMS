class Solution {
    static int check(String s,int i,int j)
    {
        
        while(i>=0&&j<s.length())
        {
            if(s.charAt(i)!=s.charAt(j))break;
            
            i--;j++;
            
        }
        return j-i-1;
    }
    public String longestPalindrome(String s) {
        int st=0;
        int max=0;
        for(int i=0;i<s.length();i++)
        {
            int even=check(s,i,i+1);
            int odd=check(s,i,i);
            int cur_max=Math.max(even,odd);
            if(cur_max>max)
            {
                max=cur_max;
                st=i-(cur_max-1)/2;
            }
        }
        return s.substring(st,st+max);
    }
}