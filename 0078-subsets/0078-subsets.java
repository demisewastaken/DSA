class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> current = new ArrayList<>();
        subSets(nums, 0, current);
        return ans;
    }

    public void subSets(int[] nums, int i, List<Integer> current) {
        if (i >= nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[i]);
        subSets(nums, i + 1, current);

        current.remove(current.size() - 1);
        subSets(nums, i + 1, current);
    }

}