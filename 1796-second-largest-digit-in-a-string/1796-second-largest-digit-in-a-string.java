class Solution {
    public int secondHighest(String s) {
        List<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        int max = -1;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                int num = s.charAt(i) - '0';
                if (!set.contains(num)) {
                    set.add(num);
                    list.add(num);
                }
            }
        }
        Collections.sort(list);
        if (list.size() - 2 < 0) return -1;
        return list.get(list.size() - 2);
        
    }
}