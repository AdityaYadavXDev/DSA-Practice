class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minSubarr=Integer.MAX_VALUE;
        int sum = 0;
        int n = nums.length;
        int i=0;
        int j= 0;
        while(j<n){
            sum += nums[j];
            while(sum >= target){
                minSubarr = Math.min(minSubarr,j-i+1);
                sum -= nums[i];
                i++;
            }
            j++;
        }
        return minSubarr == Integer.MAX_VALUE ? 0 : minSubarr;
    }
}