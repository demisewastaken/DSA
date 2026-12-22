class Solution {
    public int minDeletion(String s, int k) {
        int unique = 0;
        
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 97;
            if (freq[idx] == 0) unique++;
            freq[idx]++;
        }

        if (unique <= k) return 0;
        Arrays.sort(freq);
        int count = 0;
        int i = 0;
        int req = unique - k;
        while (req > 0) {
            if (freq[i] != 0) {
                req--;
                count += freq[i];
            }
            i++;
        }
        return count;


    }
}