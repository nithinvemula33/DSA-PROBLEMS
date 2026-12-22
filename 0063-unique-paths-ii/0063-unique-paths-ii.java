class Solution {
    int dp[][];
    int find(int m,int n,int i,int j,int[][]ob)
    {
        if(i==m-1&&j==n-1)return 1;
        if(i>=m||j>=n)return 0;
        if(ob[i][j]==1)return 0;
        if(dp[i][j]!=-1)return dp[i][j];
        int down=find(m,n,i+1,j,ob);
        int right=find(m,n,i,j+1,ob);
        return dp[i][j]= down+right;
    }
    public int uniquePathsWithObstacles(int[][] ob) {
         dp=new int[ob.length][ob[0].length];
        if(ob[ob.length-1][ob[0].length-1]==1)return 0;
        for(int[] arr:dp)
        Arrays.fill(arr,-1);
        return find(ob.length,ob[0].length,0,0,ob);
    }
}