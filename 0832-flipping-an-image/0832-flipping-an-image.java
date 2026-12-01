class Solution {
    static int[] rev(int[] arr)
    {
        int i=0,j=arr.length-1;
        while(i<j)
        {
            int t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;
            i++;j--;
        }
        invert(arr);
        return arr;
    }
    static void invert(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==0)arr[i]=1;
            else if(arr[i]==1)arr[i]=0;
        }
    }
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0;i<image.length;i++)
        {
           image[i]= rev(image[i]);
        }
        return image;
    }
}