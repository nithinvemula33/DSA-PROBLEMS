class Solution {
    public String orderlyQueue(String s, int k) {
        if(k>1)
        {
            char[]arr=s.toCharArray();
            Arrays.sort(arr);
            return new String(arr);
        }
        
            String x=s;
            int n=s.length(),i=1;
            s=s+s;
            while(i<n)
            {
                String s2=s.substring(i,i+n);
                int c=x.compareTo(s2);
                if(c>0)x=s2;
                i++;
            }
            
        
        return x;
    }
}