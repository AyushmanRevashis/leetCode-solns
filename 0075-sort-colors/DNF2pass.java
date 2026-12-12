class Solution {
   public void sortColors(int[] nums) {
        int n = nums.length;
        int zeroCount = 0, oneCount = 0, twoCount = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                zeroCount++;
            } else if (nums[i] == 1) {
                oneCount++;
            } else {
                twoCount++;
            }
        }
        int idx = 0;
        for (int i = 0; i < zeroCount; i++) {
            nums[idx++] = 0;
        }
        for (int i = 0; i < oneCount; i++) {
            nums[idx++] = 1;
        }
        for (int i = 0; i < twoCount; i++) {
            nums[idx++] = 2;
        }
    }
}
