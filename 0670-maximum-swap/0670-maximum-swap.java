class Solution {
    public int maximumSwap(int num) {
        StringBuilder sb = new StringBuilder(String.valueOf(num));
        
        for (int i = 0; i < sb.length(); i++) {
            int curr = sb.charAt(i) - '0';
            int max = curr;
            int maxIndex = i;
            for (int j = i + 1; j < sb.length(); j++) {
                if (sb.charAt(j) - '0' >= max) {
                    max = sb.charAt(j) - '0';
                    maxIndex = j;
                }
            }
            if (max > curr) {
                char temp = sb.charAt(i);
                sb.setCharAt(i, Character.forDigit(max, 10));
                sb.setCharAt(maxIndex, temp);
                return Integer.parseInt(sb.toString());
            }
        }
        return Integer.parseInt(sb.toString());
    }
}