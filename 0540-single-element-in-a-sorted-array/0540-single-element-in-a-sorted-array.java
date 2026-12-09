class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int n = nums.length;

        if (n == 1)
            return nums[0];

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (mid == 0) {
                if (nums[0] != nums[1])
                    return nums[0];

                left = mid + 2;
                continue;
            }

            if (mid == n - 1) {
                if (nums[n - 1] != nums[n - 2])
                    return nums[mid];

                right = mid - 1;
                continue;
            }

            if (nums[mid - 1] != nums[mid] &&
                    nums[mid] != nums[mid + 1]) {
                return nums[mid];
            }

            if (mid % 2 == 0) {
                if (nums[mid - 1] == nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid - 1] == nums[mid]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;

        // Brute Force Approach
        // for (int i = 0; i < nums.length - 1; i=i+2) {
        //     if (nums[i] != nums[i + 1]) {
        //         return nums[i];
        //     }
        // }
        // return -1;
    }
}