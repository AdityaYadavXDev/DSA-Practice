class Solution {
    public int pivotIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {

            int rightsum = 0;
            for (int j = i + 1; j < nums.length; j++) {
                rightsum += nums[j];
            }

            int leftsum = 0;
            for (int k = 0; k < i; k++) {
                leftsum += nums[k];
            }

            if (leftsum == rightsum) {
                return i;
            }
        }
        return -1;
    }
}