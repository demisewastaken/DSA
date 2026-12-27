class Solution {
    public int minSetSize(int[] arr) {
        int n = arr.length;
        int[] freq = new int[100000];

        for (int i = 0; i < arr.length; i++) {
            int val = arr[i];
            freq[val - 1]++;
        }

        Arrays.sort(freq);

        int ans = 0;
        int curr = n;
        for (int i = 100000-1; i >= 0; i--) {
            ans++;
            curr -= freq[i];
            if (curr <= (n /2)) return ans;
        }
        return ans;
    }
}