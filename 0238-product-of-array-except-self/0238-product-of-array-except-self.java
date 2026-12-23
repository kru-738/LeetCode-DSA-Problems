import java.util.Scanner;
import java.util.Arrays;

class Solution {
    public static int[] productExceptSelf(int[] nums) 
    {
        int n = nums.length;
        int[] prod = new int[n];

        int totalProd = 1;
        for(int i=n-1;i>=0;i--)
        {
            prod[i] = totalProd;
            totalProd = totalProd*nums[i];
        }   

        int leftProd = 1;
        for(int i=0;i<n;i++)
        {
            prod[i] = leftProd*prod[i];
            leftProd = leftProd*nums[i];
        }

        return prod;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an Array ");
        int size = sc.nextInt();

        if(size<=0)
        {
            System.out.println("Invalid size!");
            sc.close();
            return;
        }

        int[] nums = new int[size];
        System.out.println("Enter the elements in the array ");
        for(int i=0;i<nums.length;i++)
        {
            nums[i] = sc.nextInt();
        }

        int result[] = productExceptSelf(nums);

        System.out.println(Arrays.toString(result));

        sc.close();
    }

}