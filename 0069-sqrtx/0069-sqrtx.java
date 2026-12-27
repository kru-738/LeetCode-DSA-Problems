class Solution {
    public int mySqrt(int x) 
    {
        if(x==1)
        {
            return 1;
        }
        int left = 1;
        int right = x/2;
        int ans = 0;

        while(left<=right)
        {
            int mid = left+(right-left)/2;
            if(mid==x/mid)
            {
                ans = mid;
                return ans;
            }else if(mid>x/mid)
            {
                right = mid-1;
            }else
            {
                ans = mid;
                left = left+1;
            }
        }   
        return ans; 
    }
}