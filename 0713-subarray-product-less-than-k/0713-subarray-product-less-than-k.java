class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            long prod = 1;
            for (int j = i; j < n; j++) {
                // use for calculate each of product of subarray
                prod *= nums[j];
                // there is check also product is less than k 
                if (prod >= k) {
                    break;
                }
                count++;
            }

        }
        return count;
    }
}