class Solution {
    public String reverseWords(String s) 
    {
        String trimmed = s.trim();
        if(trimmed.isEmpty())
        {
            return "";
        }    

        String[] str = trimmed.split("\\s+");
        StringBuilder sb = new StringBuilder(trimmed.length());

        for(int i=str.length-1;i>=0;i--)
        {
            sb.append(str[i]);
            if(i>0)
            {
                sb.append(" ");
            }
        }

        return new String(sb);
    }
}