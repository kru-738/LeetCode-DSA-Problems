class Solution {
    public boolean canConstruct(String ransomNote, String magazine)
    {

        if(ransomNote.length()>magazine.length())
        {
            return false;
        }

        int[] ch = new int[26];

        ransomNote = ransomNote.toLowerCase();
        magazine = magazine.toLowerCase();

        for(int i=0;i<magazine.length();i++)
        {
            ch[magazine.charAt(i)-'a']++;
        }    

        for(int i=0;i<ransomNote.length();i++)
        {
            int indx = ransomNote.charAt(i)-'a';
            ch[indx]--;
            if(ch[indx]<0)
            {
                return false;
            }
        }

        return true;
    }
}