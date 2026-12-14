class Solution {
    static boolean check(String s)
    {
        int i=0;
        int j=s.length()-1;
        while(i<j)
        {
            if(s.charAt(i)!=s.charAt(j))return false;
            else {
                i++;j--;
            }
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        // if(check(s)) return true;
        // else
            int i=0,j=s.length()-1;
          while(i<j)  
        {
           
            if(s.charAt(i)!=s.charAt(j))
            {
                return(check(s.substring(i+1,j+1))||check(s.substring(i,j)));
                
            }
            else 
            {
                i++;j--;
            }
        }
        
        return true;
    }
}