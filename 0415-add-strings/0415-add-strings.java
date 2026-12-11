class Solution {
    public String addStrings(String num1, String num2) 
    {
        int len1 = num1.length()-1;
        int len2 = num2.length()-1;

        int carry = 0;

        StringBuilder sb = new StringBuilder();

        while(len1>=0 || len2>=0 || carry>0)
        {
            int digit1 = (len1>=0) ? num1.charAt(len1) - '0' : 0;
            int digit2 = (len2>=0) ? num2.charAt(len2) - '0' : 0;

            int sum = digit1+digit2+carry;
            carry = sum/10;
            sum = sum%10;

            sb.append(sum);
            len1--;
            len2--;
        }    
        return sb.reverse().toString();
    }
}