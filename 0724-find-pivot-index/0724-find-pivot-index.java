class Solution {
    public int pivotIndex(int[] nums) {

        // Array ke saare elements ka total sum nikaalo
        int totalSum = 0;

        for(int num : nums){
            totalSum += num;
        }

        //Left side ka sum maintain karenge
        int leftSum = 0;

        //Har index ko pivot maan kar check karenge
        for(int i = 0; i < nums.length; i++){

            // Right sum = Total sum - Left sum - Pivot element
            int rightSum = totalSum - leftSum - nums[i];

            // Check equal element, then return index
            if(leftSum == rightSum){
                return i;
            }

            // Current pivot ko left sum mein add karenge
            // Taaki next index ke liye left update kare
            leftSum += nums[i];
        }
        return -1;
    }
}