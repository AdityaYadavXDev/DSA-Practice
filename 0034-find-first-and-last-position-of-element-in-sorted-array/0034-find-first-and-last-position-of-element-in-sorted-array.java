class Solution {
    public int[] searchRange(int[] nums, int target) {

        int first = -1;
        int last = -1;
        // First occurece check, so only check in left side se mid takk ka
        int left = 0;
        int low  = 0;
        int right = nums.length-1;
        int high = nums.length-1;
        while(left <= right){
            int mid = left + (right - left)/2;
            if(nums[mid] == target){
                first = mid;
                right = mid-1;
            }
            else if(nums[mid] > target){
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }

        // second occurence, then check mid to right side section last occur
        while(low <= high){
            int mid = low + (high - low)/2;
            if(nums[mid] == target){
                last = mid;
                low = mid + 1;
            }
            else if(nums[mid] > target){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return new int[]{first, last};
    }
}