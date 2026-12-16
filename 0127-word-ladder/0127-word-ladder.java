class Solution {
    public int ladderLength(String b, String e, List<String> w) {
        if(!w.contains(e))return 0;
        HashSet<String> word=new HashSet<>(w);
      Queue<String>q=new LinkedList<>();
      q.add(b);
      int ans=0;
      while(!q.isEmpty())
      {
        int n=q.size();
        for(int i=0;i<n;i++)
        {
            String cur=q.poll();
            if(cur.equals(e))return ans+1;
            char arr[]=cur.toCharArray();
            for(int j=0;j<arr.length;j++)
            {
                char org=arr[j];
                for(char ch='a';ch<='z';ch++){
                    arr[j]=ch;
                String changed=new String(arr);
                if(word.contains(changed))
                {
                    q.add(changed);
                    word.remove(changed);
                }
                }
            arr[j]=org;
            }

        }
        ans++;
      }
      return 0;
     
    }

}