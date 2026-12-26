class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] array = new int[101];
        for (int i = 0; i < bulbs.size(); i++) {
            array[bulbs.get(i)]++;
        }

        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (array[i] % 2 != 0) {
                ans.add(i);
            }
        }
        return ans;
    }
}