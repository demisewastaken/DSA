class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            String s = arr[i];

            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        int unique = 1;
        for (int i = 0; i < arr.length; i++) {
            int freq = map.get(arr[i]);
            if (freq == 1 && unique == k) return arr[i];
            if (freq == 1) unique++;
        
        }
        return "";
    }
}