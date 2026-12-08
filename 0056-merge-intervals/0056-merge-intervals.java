class Solution {
    public int[][] merge(int[][] in) {
        List<int[]>lt=new ArrayList<>();
       Arrays.sort(in,(a,b)->(a[0]-b[0]));
       lt.add(in[0]);
       for(int i=1;i<in.length;i++)
       {
        int st=in[i][0];
        int end=in[i][1];
        if(lt.get(lt.size()-1)[1]>=st)
        {
            lt.get(lt.size()-1)[1]=Math.max(end,lt.get(lt.size()-1)[1]);
        }
        else
        {
            lt.add(in[i]);
        }

       }
       int[][] nums=new int[lt.size()][2];
       for(int i=0;i<lt.size();i++)
       {
        nums[i][0]=lt.get(i)[0];
        nums[i][1]=lt.get(i)[1];
       }
       return nums; 
    }
}