class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> current = new ArrayList<>();
        per(nums, 0, current);
        return ans;
    }

    public void per(int[] nums, int i, List<Integer> current) {
        if (i >= nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }
        int num = nums[i];
        int size = current.size();
        for (int j = 0; j <= size; j++) {
            List<Integer> temp = new ArrayList<>(current);
            temp.add(j, num);
            per(nums, i + 1, temp);
        }
    }
}