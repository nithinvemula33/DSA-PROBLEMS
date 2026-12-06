class Solution {
    public boolean lemonadeChange(int[] bills) {
        int c1=0;
        int c2=0;
        for(int i=0;i<bills.length;i++)
        {
            if(bills[0]==20 || bills[0]==10) return false;
            if(bills[i]==5) c1++;
            else if(bills[i]==10){
                if(c1==0) return false;
                else c1--;c2++;
            }
            else{
                if(c1>0 && c2>0 )
                {
                    c1--;
                    c2--;
                }
                else if (c1>=3) c1-=3;
                else  return false;
            }
        }return true;
    }
}