class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        Arrays.sort(banned);

        int count = 0;
        int sum = 0;
        int j = 0;

        for (int i = 1; i <= n; i++) {

            while (j < banned.length && banned[j] < i) {
                j++;
            }

            if (j < banned.length && i == banned[j]) {
                continue;
            }

            if (sum + i <= maxSum) {
                count++;
                sum += i;
            } else {
                break;
            }
        }

        return count;
    }
}