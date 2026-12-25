class Solution {
    public int[] twoSum(int[] nums, int t) {
        int  arr[]=new int[2];
        int n=nums.length;
        if(n==2)
        {
            arr[0]=1;
            arr[1]=2;
            
        }int i=0;
        int j=n-1;
        while(i<j)
        {
            if(nums[i]+nums[j]==t)
            {
                arr[0]=i+1;
                arr[1]=j+1;
                break;
            }
            if(nums[i]+nums[j]>t){j--;}
            if(nums[i]+nums[j]<t){i++;}
        }
       
        
        return arr;
    }
}