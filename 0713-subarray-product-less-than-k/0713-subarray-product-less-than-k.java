class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k <= 1){
            return 0;
        }
        int n = nums.length;
        int left = 0;
        int right = 0;
        int count = 0;
        long prod = 1;
        while(right < n){
            prod *= nums[right];

            while(prod >= k){
                prod /= nums[left];         // [10,5,2]-- [5,2], i =1;
                left++;
            }
            count+= right - left + 1;    // 3-0+1=4, count total subarry in given array
            right++;
        }
        return count;
    }
}