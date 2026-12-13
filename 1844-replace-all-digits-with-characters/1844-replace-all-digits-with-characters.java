class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i = 1; i <  s.length(); i+=2) {
            char temp = replace(s.charAt(i), s.charAt(i - 1) - '0');
            sb.setCharAt(i, temp);
        }
        return sb.toString();
    }
    char replace(char c, int x) {
        return (char)(c+x);
    }

}