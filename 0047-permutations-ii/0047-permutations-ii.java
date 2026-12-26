class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    HashSet<List<Integer>> set = new HashSet<>();
    public List<List<Integer>> permuteUnique(int[] nums) {
        per(nums, 0, new ArrayList<>());
        return ans;
    }

    public void per(int[] nums, int i, List<Integer> current) {
        if (i >= nums.length) {
            
            if (!set.contains(current)) {
                ans.add(new ArrayList<>(current));
                set.add(new ArrayList<>(current));
            }
            return;
        }
        
        int boundary = current.size();
        for (int j = 0; j <= boundary; j++) {
            List<Integer> list = new ArrayList<>(current);
            list.add(j, nums[i]);
            per(nums, i + 1, list);
        }
    }
}