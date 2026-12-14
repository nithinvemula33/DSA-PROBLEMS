class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer>ans=new ArrayList<Integer>();
        if(s.length()<p.length())return ans;
        int[]pa=new int[26];
        int[]sa=new int[26];
        for(int i=0;i<p.length();i++)
        {
            pa[p.charAt(i)-'a']++;
            sa[s.charAt(i)-'a']++;
        }
        for(int i=0;i<s.length()-p.length();i++)
        {
            if(Arrays.equals(sa,pa))ans.add(i);
            sa[s.charAt(i+(p.length()))-'a']++;
            sa[s.charAt(i)-'a']--;
        }
        if(Arrays.equals(sa,pa))ans.add(s.length()-p.length());
        return ans;
    }
}