class Solution {
    public boolean canConstruct(String rn, String m) {
      int [] arr1=new int[27];  
      //int [] arr2=new int[27];  
      for(int i=0;i<rn.length();i++)
      {
        arr1[rn.charAt(i)-'a']++;
      }
      for(int i=0;i<m.length();i++)
      {
        arr1[m.charAt(i)-'a']--;
      }
    for(int i:arr1)
    {
        if(i>0)return false;
    }
    return true;
    }

}