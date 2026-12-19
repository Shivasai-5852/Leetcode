class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int temp = 0;
        for(String word : words)
        {
            if(word.length() > s.length() - temp)
            {
                return false;
            }
            for(int i = 0; i < word.length(); i++)
            {
                if(s.charAt(temp) != word.charAt(i))
                {
                    return false;
                }
                temp++;
            }
            if(temp == s.length())
            {
                return true;
            }
        }
        return false;
    }
}