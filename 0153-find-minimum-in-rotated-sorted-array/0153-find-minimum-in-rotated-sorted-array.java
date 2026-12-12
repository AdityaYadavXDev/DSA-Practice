class Solution {
    public int findMin(int[] nums) {
        // this is check boundary Case and Case 1) when find min value in index 
        int low = 0;
        int high = nums.length - 1;

        while(low < high) {

            int mid = low + (high - low) / 2;

            if(nums[mid] > nums[high]) {
                low = mid + 1;
            }
            else {
                high = mid;
            }
        }
        return nums[low];

        // Optimal Approach --O(n log n)
        // Arrays.sort(nums);
        // return nums[0];
    }
}