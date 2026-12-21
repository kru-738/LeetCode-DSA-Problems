import java.util.*;
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) 
    {
        List<Boolean> list = new ArrayList<>();
        int greatestCandie = 0;
        
        for(int max:candies)
        {
            if(max>greatestCandie)
            {
                greatestCandie = max;
            }
        }

        for(int candy:candies)
        {
            list.add(candy + extraCandies>=greatestCandie);
        }

        return list;
            
    }
}