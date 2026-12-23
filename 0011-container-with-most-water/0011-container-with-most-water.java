class Solution {
    public int maxArea(int[] nums) {
        int a1=0,a2=0;
        int j=nums.length-1;
        int i=0;
        while(i<j)
        {
            if(nums[j]>nums[i])
            {
                a2=nums[i]*(j-i);
                i++;
            }
            else
            {
                a2=nums[j]*(j-i);
                j--;
            }
            a1=Math.max(a1,a2);
                
        
        }return a1;
    }
}