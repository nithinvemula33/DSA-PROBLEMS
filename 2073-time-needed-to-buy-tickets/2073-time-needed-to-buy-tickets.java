class Solution {
    public int timeRequiredToBuy(int[] t, int k) {
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<t.length;i++)
        {
            q.add(i);
        }
        int c=0;
        while(!q.isEmpty())
        {
            int x=q.poll();
            t[x]-=1;
            if(t[x]>0)q.add(x);
            c++;
            if(x==k&&t[x]==0)return c;
            

            
        }
        return c;
        
    }
}