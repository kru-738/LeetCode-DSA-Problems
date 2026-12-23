class Solution {
    public boolean isHappy(int n) 
    {
        HashSet<Integer> set = new HashSet<>();
        set.add(n);

        int sum = 0;

        while(n!=0)
        {
            int digit = n%10;
            sum+=(digit*digit);
            n=n/10;

            if(n==0)
            {
                if(sum==1)
                {
                    return true;
                }

                if(set.contains(sum))
                {
                    return false;
                }

                set.add(sum);
                n=sum;
                sum=0;
            }
        }
        return false;
    }       
}