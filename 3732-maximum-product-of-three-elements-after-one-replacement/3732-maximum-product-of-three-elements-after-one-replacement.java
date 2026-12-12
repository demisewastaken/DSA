class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int i = 0;
        int j = nums.length - 1;

        long num1 = 0;
        long num2 = 0;
        long num3 = 0;

        for (int k = 0; k < 3; k++) {
            long x;

            if (Math.abs((long) nums[j]) >= Math.abs((long) nums[i])) {
                x = nums[j];
                j--;
            } else {
                x = nums[i];
                i++;
            }

            if (k == 0) {
                num1 = x;
            } else if (k == 1) {
                num2 = x;
            } else {
                num3 = x;
            }
        }

        if (Math.abs(num1) <= Math.abs(num2) &&
            Math.abs(num1) <= Math.abs(num3)) {

            return Math.abs(100000L * num2 * num3);

        } else if (Math.abs(num2) <= Math.abs(num1) &&
                   Math.abs(num2) <= Math.abs(num3)) {

            return Math.abs(100000L * num1 * num3);

        } else {

            return Math.abs(100000L * num1 * num2);
        }
    }
}