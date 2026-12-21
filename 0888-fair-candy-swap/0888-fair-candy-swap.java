class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int sumA = 0, sumB = 0;
        for (int a : aliceSizes) sumA += a;

        Set<Integer> bob = new HashSet<>();
        for (int b : bobSizes) {
            sumB += b;
            bob.add(b);
        }

        int diff = (sumB - sumA) / 2;
        for (int a : aliceSizes) {
            if (bob.contains(a + diff)) return new int[]{a, a + diff};
        }
        return new int[0];
    }
}