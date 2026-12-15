class Solution {
    public boolean checkIfExist(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], i);
        }
        for (int i = 0; i < arr.length; i++) {
            Integer idx = map.get(arr[i] * 2);
            if (idx != null && idx != i) {
                return true;
            }
        }
        return false;

    }

}