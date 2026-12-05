class Solution {
    static String rev(String s)
    {
        String x="";
        for(int i=s.length()-1;i>=0;i--)
        {
            x+=s.charAt(i);
        }
        return x;
    }
    public String reversePrefix(String word, char ch) {
        String s="";
        if(!word.contains(""+ch))return word;
        else
        {
            
            for(int i=0;i<word.length();i++)
            {
                if(word.charAt(i)==ch)
                {
                    s+=rev(word.substring(0,i+1))+word.substring(i+1,word.length());
                    break;
                }
            }
        }
        return s;
    }
}