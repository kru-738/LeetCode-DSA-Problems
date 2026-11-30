import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

class Solution {
    public int[][] merge(int[][] intervals) 
    {
        Arrays.sort(intervals, (int[] x, int[] y) -> Integer.compare(x[0],y[0]));

        List<int[]> list = new ArrayList<>();

        int[] currentInterval = intervals[0];
        list.add(currentInterval);   

        for(int[] a : intervals)
        {
            if(a[0]<=currentInterval[1])
            {
                currentInterval[1] = Math.max(currentInterval[1], a[1]);
            }else{
                  currentInterval = a;
                  list.add(currentInterval);  
            }
        }

        int[][] result = list.toArray(new int[list.size()][2]);
        return result;
    }
}