class Solution {
    public int maxProduct(int[] nums) {
        int j=nums.length-1;
        int max=Integer.MIN_VALUE,suf=1,pre=1;
        for(int i=0;i<nums.length;i++)
        {
            if(pre==0)pre=1;
            if(suf==0)suf=1;
            pre*=nums[i];
            suf*=nums[j--];
            max=Math.max(max,Math.max(pre,suf));
        }
        return max;
    }
}