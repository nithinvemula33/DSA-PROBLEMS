class Solution {
    int dp[];
    int find(int[] nums,int i,int st,int end)
    {
        if(i>end)return 0;
        if(dp[i]!=-1)return dp[i];
        int pick=nums[i]+find(nums,i+2,st,end);
        int npick=find(nums,i+1,st,end);
        return dp[i]=Math.max(pick,npick);
    }
    public int rob(int[] nums) {
        if(nums.length==1)return nums[0];
        dp=new int[nums.length];
        Arrays.fill(dp,-1);
        int a=find(nums,0,0,nums.length-2);
        Arrays.fill(dp,-1);
        int b=find(nums,1,1,nums.length-1);
        return Math.max(a,b);
    }
}