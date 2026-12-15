class Solution {
    boolean[] vis;
    void dfs(int node,List<List<Integer>> adj)
    {
        if(vis[node])return;
        vis[node]=true;
        for(int i:adj.get(node))
        {
            if(!vis[i])
            dfs(i,adj);
        }
        

    }
    public int findCircleNum(int[][] d) {
      List<List<Integer>>mat=new ArrayList<>();
     for(int i=0;i<d.length;i++)
     {
        mat.add(new ArrayList<Integer>());
     }
     for(int i=0;i<d.length;i++)
     {
        for(int j=0;j<d[0].length;j++)
        {
            if(d[i][j]==1)
            mat.get(i).add(j);
        }
     }
    int c=0;
      vis=new boolean[mat.size()];
      for(int i=0;i<mat.size();i++)
      {
        if(!vis[i])
        {
            c++;
            dfs(i,mat);
        }
      }
        return c;
    }
}