class Solution {
    int total = 0;
    int n = 0;
    int[] w;
    public Solution(int[] w) {
        n = w.length;
        this.w = new int[n];
        this.w[0] = w[0];
        for (int i = 1; i < n; i++) {
            this.w[i] = w[i] + this.w[i - 1];
        }
        total = this.w[n - 1];
    }
    
    public int pickIndex() {
        Random random = new Random();
        int target = random.nextInt(total) + 1;

        int left = 0;
        int right = n - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (w[mid] < target) {
                left += 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */