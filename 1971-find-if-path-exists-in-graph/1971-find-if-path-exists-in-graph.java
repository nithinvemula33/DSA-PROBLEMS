class Solution {
    boolean vis[];
    boolean ans;
    void dfs(int node,List<List<Integer>>adj,int d) 
    {
        if(vis[node])return;
        if(ans)return;
        if(node==d){ans=true;return;}
        vis[node]=true;
        for(int i:adj.get(node))
        {
            if(!vis[i])
            dfs(i,adj,d);
        }

    }
    public boolean validPath(int n, int[][] edges, int src, int d) {
        List<List<Integer>>mat=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            mat.add(new ArrayList<Integer>());
        }
        vis=new boolean[mat.size()];
        for(int arr[]:edges)
        {
            int u=arr[0];
            int v=arr[1];
            mat.get(u).add(v);
            mat.get(v).add(u);
        }
        dfs(src,mat,d);


        return ans;
    }
}