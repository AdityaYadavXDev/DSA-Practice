class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxSum = Double.NEGATIVE_INFINITY;

        int n = nums.length;

        for (int i = 0; i < n - k + 1; i++) {
            // use for check all time sum of each element 
            int sum = 0;

            for (int j = i; j < i + k; j++) {
                sum += nums[j];
            }

            // use for avg value of subarray
            double avg = (double) sum / k;
            // use bulit in function to compare it find maxsubarray
            maxSum = Math.max(avg, maxSum);
        }
        return maxSum;
    }
}