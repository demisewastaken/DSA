class Solution {
    public int longestPalindrome(String s) {
        int[] freq = new int[52];
        for (int i = 0; i < s.length(); i++) {
            char temp = s.charAt(i);
            if (temp >= 'A' && temp <= 'Z') {
                freq[temp - 65] += 1;
            } else {
                freq[temp - 71] += 1;
            }
        }
        boolean odd = false;
        int count = 0;
        for (int i = 0; i < 52; i++) {
            if (freq[i] % 2 == 0) {
                count += freq[i];
            } else {
                odd = true;
                count += (freq[i] - 1);
            }
        }
        if (odd) return count + 1;
        return count;
    }
}