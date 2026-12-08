class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] prefix = new long[n];
        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }

        int min = -1;
        long val = Long.MAX_VALUE;

        for (int i = 0; i < n - 1; i++) {
            long diff = Math.abs(
                (prefix[i] / (i + 1)) -
                (prefix[n - 1] - prefix[i]) / (n - i - 1)
            );

            if (diff < val) {
                val = diff;
                min = i;
            }
        }

        long lastAvg = prefix[n - 1] / n;

        if (lastAvg < val) {
            min = n - 1;
        }

        return min;
    }
}