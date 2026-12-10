class Solution {
    public int[][] insert(int[][] in, int[] ni) {
        List<int[]>lt=new ArrayList<>();
        for(int i=0;i<in.length;i++)
        {
            lt.add(in[i]);
        }
        lt.add(ni);
        Collections.sort(lt,(a,b)->(a[0]-b[0]));
        List<int[]>al=new ArrayList<>();
        al.add(lt.get(0));
        for(int i=0;i<lt.size();i++)
        {
            int st=lt.get(i)[0];
            int end=lt.get(i)[1];
            if(al.get(al.size()-1)[1]>=st)
            {
                al.get(al.size()-1)[1]=Math.max(al.get(al.size()-1)[1],end);
            }
            else
            {
                al.add(lt.get(i));
            }
        }
        int[][] arr=new int[al.size()][2];
        for(int i=0;i<al.size();i++)
        {
            arr[i][0]=al.get(i)[0];
            arr[i][1]=al.get(i)[1];
        }
        return arr;
    }
}