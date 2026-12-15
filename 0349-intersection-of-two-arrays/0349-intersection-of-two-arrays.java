class Solution {
    public int[] intersection(int[] nums1, int[] nums2) 
    {
      boolean[] seen = new boolean[1001];

      for(int i:nums1)
      {
        seen[i]=true;
      }

      List<Integer> intersect = new ArrayList<>();
      for(int b:nums2)
      {
        if(seen[b])
        {
            intersect.add(b);
            seen[b] = false;
        }
      }

      int[] result = new int[intersect.size()];
      for(int i=0;i<intersect.size();i++)
      {
        result[i] = intersect.get(i);
      }

      return result;
    }
}