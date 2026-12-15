class Solution {
    public int climbStairs(int n) 
    {
        if(n<=0)
        {
            System.out.println("Invalid size!");
            return -1;
        }

        if(n==1)
        {
            return 1;
        }
        int prev = 1;
        int current = 2;

        for(int i=3;i<=n;i++)
        {
            int currentWays = prev+current;
            prev = current;
            current = currentWays;
        }    

        return current;

    }
}