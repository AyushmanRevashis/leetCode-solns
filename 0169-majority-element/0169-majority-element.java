class Solution {
  public int majorityElement(int[] nums) {
        int n = nums.length;
        int maxElement = 0;
        int vote = 0;
        for (int i = 0; i < n; i++) {
            if (vote == 0) {
                maxElement = nums[i];
            }
            if (maxElement == nums[i]) {
                vote++;
            } else {
                vote--;
            }
        }
        return maxElement;
    }
}