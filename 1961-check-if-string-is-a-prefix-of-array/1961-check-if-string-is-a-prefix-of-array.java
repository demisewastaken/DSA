
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            for (int k = 0; k < word.length(); k++) {
                if (j >= s.length() || s.charAt(j) != word.charAt(k)) {
                    return false;
                }
                j++;
            }

            if (j == s.length()) {
                return true;
            }
        }

        return false;
    }
}
