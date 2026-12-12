class Solution {
  public int majorityElement(int[] nums) {
        int n = nums.length;
        int maxCount = Math.floorDiv(n, 2);
        Arrays.sort(nums);
        int maxElement = 0;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = i; j < n; j++) {
                if (nums[j] == nums[i]) {
                    count++;
                } else {
                    break;
                }
            }
            if (count > maxCount) {
                maxElement = nums[i];
            }
        }
        return maxElement;
    }
}