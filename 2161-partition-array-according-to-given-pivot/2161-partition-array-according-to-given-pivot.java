class Solution {
    public int[] pivotArray(int[] nums, int p) {
       int[]arr=new int[nums.length];
       int x=0;
       for(int i=0;i<nums.length;i++)
       {
        if(nums[i]<p)arr[x++]=nums[i];
       } 
       for(int i=0;i<nums.length;i++)
       {
        if(nums[i]==p)arr[x++]=nums[i];
       } 
       for(int i=0;i<nums.length;i++)
       {
        if(nums[i]>p)if(x<arr.length)arr[x++]=nums[i];
       } 
       return arr;
    }
}