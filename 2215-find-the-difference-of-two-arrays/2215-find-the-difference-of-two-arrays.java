import java.util.HashSet;
import java.util.*;

class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) 
    {
       HashSet<Integer> set1 = new HashSet<>();
       HashSet<Integer> set2 = new HashSet<>();   
       

       for(int i:nums1)
       {
        set1.add(i);
       }
       for(int i:nums2)
       {
        set2.add(i);
       }

       HashSet<Integer> diff = new HashSet<>(set1);
       diff.removeAll(set2);

        set2.removeAll(set1);

        return Arrays.asList(new ArrayList<>(diff),new ArrayList<>(set2));
         
    }
}