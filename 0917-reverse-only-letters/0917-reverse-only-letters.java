class Solution {
    public String reverseOnlyLetters(String s) {
        char[] ch=s.toCharArray();
        String x="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        int i=0;
        int j=ch.length-1;
        while(i<j)
        {
            if(x.contains(""+ch[i])&&x.contains(""+ch[j]))
            {
                char t=ch[i];
                ch[i]=ch[j];
                ch[j]=t;
                i++;j--;
            }
            else if(x.contains(""+ch[i])&&!x.contains(""+ch[j]))j--;
            else if(!x.contains(""+ch[i])&&x.contains(""+ch[j]))i++;
            else{i++;j--;};

        }

        return new String(ch);
    }
}