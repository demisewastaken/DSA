class Solution {
    int sum = 0;
    public int subsetXORSum(int[] nums) {
        subSet(nums, 0, 0);
        return sum;
    }

    void subSet(int[] nums, int i, int xor) {
        if (i >= nums.length){
            sum += xor;
            return;
        }
        subSet(nums, i + 1, xor ^ nums[i]);
        subSet(nums, i + 1, xor);
    }

}