class Solution {
    public int findCenter(int[][] edges) {
        int[] array = new int[100000 + 1];

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            array[u]++;
            array[v]++;
        }
        int max = Integer.MIN_VALUE;
        int maxIndex = -1;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
                maxIndex = i;
            }
        }
        return maxIndex;
    }
}