class Solution {
    public String replaceDigits(String s) {
        char[] c = s.toCharArray();
        for(int i = 0; i < s.length(); i++)
        {
            if(Character.isDigit(c[i]))
            {
                int j = c[i] - '0';
                c[i] = (char)(c[i - 1] + j);
            }
        }
        String temp = "";
        for(int i = 0; i < s.length(); i++)
        {
            temp += String.valueOf(c[i]);
        }
        return temp;
    }
}