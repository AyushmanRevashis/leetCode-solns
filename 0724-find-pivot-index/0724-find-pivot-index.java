class Solution {
 public int pivotIndex(int[] nums) {
        int n = nums.length;
        int ansIdx = -1;
        int[] pSum = new int[n];
        int[] sSum = new int[n];
        pSum[0] = nums[0];
        sSum[n - 1] = nums[n - 1];
        sSum[n - 1] = nums[n - 1];
        for (int i = 1; i < n; i++) {
            pSum[i] = pSum[i - 1] + nums[i];
        }
        for (int i = n - 2; i >= 0; i--) {
            sSum[i] = sSum[i + 1] + nums[i];
        }
        for (int i = 0; i < n; i++) {
            if (pSum[i] == sSum[i])
                return i;
        }
        return -1;
    }
}