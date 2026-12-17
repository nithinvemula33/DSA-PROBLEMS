class Solution {
    public boolean canFinish(int n, int[][] pre) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<ArrayList<Integer>>();
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<pre.length;i++)
        {
            adj.get(pre[i][1]).add(pre[i][0]);
        }
        ArrayList<Integer>al=new ArrayList<Integer>();
        int arr[]=new int[n];
        for(int i=0;i<adj.size();i++)
        {
            for(int j=0;j<adj.get(i).size();j++)
            {
                arr[adj.get(i).get(j)]++;
            }
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==0)q.add(i);
        }
        while(!q.isEmpty())
        {
            int x=q.poll();
            al.add(x);
            for(int i:adj.get(x))
               { arr[i]--;
                if(arr[i]==0)q.add(i);}
            
        }
        return al.size()==n;
        
    }

}