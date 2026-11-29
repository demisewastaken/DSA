class Solution {
    public boolean isPerfectSquare(int num) {
        int min = 1;
        int max = 46340;

        while (min <= max) {
            int mid = min + (max - min) / 2;
            int sqr = mid * mid;
            if (sqr == num) {
                return true;
            } else if (sqr > num) {
                max = mid - 1;
            } else {
                min = mid + 1;
            }
        }
        return false;
    }
}