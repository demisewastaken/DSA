class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int min = arrays.get(0).get(0);
        int max = arrays.get(0).get(arrays.get(0).size() - 1);
        int global = Integer.MIN_VALUE;
        for (int i = 1; i < arrays.size(); i++) {
            int tempMIN = arrays.get(i).get(0);
            global = Math.max(global, max - tempMIN);
        
            int tempMAX = arrays.get(i).get(arrays.get(i).size() - 1);
            global = Math.max(global, tempMAX - min);

            min = Math.min(min, tempMIN);
            max = Math.max(max, tempMAX);
        }

        return global;
    }
}