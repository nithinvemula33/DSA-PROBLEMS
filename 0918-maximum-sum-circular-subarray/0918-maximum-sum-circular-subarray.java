class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int max=Integer.MIN_VALUE,sum1=0,total=0,sum2=0,min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            total+=nums[i];
            sum1=Math.max(sum1+nums[i],nums[i]);
            max=Math.max(sum1,max);
            sum2=Math.min(sum2+nums[i],nums[i]);
            min=Math.min(sum2,min);  
        }
        if(max<0)return max;
        else return Math.max(total-min,max);
    }
}