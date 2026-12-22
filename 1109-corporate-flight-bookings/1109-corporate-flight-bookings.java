class Solution {
    public int[] corpFlightBookings(int[][] b, int n) {
        int[]arr=new int[n];
        for(int[]al:b)
        {
            int st=al[0];
            int end=al[1];
            int x=al[2];
            arr[st-1]+=x;
            if(end<n)arr[end]-=x;
        }
        int pre=arr[0];
        for(int i=1;i<n;i++)
        {
            arr[i]+=pre;
            pre=arr[i];
        }
        return arr;
    }
}