class Solution {
 public int pivotIndex(int[] nums) {
        int n = nums.length;
        int right = 0;
        for (int x : nums)
            right += x;
        int left = 0;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            if (left == right)
                return i;
            right -= nums[i];
        }
        return -1;
    }
}