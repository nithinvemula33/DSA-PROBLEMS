class Solution {
    public int longestOnes(int[] nums, int k) {
        int x=0,c=0,i=0,j=0,z=0;
        while(j<nums.length)
        {
            if(nums[j]==1)
            {
                c++;j++;
            }
            else if(nums[j]==0&&z<k)
            {
                c++;j++;z++;
            }
            else
            {
                if(nums[i]==1)
                {
                    while(nums[i]==1)
                    {
                        i++;
                        c--;
                    }
                }
                if(nums[i]==0)
                {
                    i++;
                    j++;
                   
                }
            }
            x=Math.max(x,c);
        }
        return x;

    }
}