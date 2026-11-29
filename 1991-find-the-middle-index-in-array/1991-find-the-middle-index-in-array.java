class Solution {
    public int findMiddleIndex(int[] nums) {

        // initalize TotalSum 
        int totalSum = 0;
        for(int arr: nums){
            totalSum +=arr;
        }

        // calculate the left sum and right to subtract Total sum to get Left & right valur Campare it 
        int leftSum = 0;
        for(int i = 0; i < nums.length; i++){
            int rightSum = totalSum - leftSum - nums[i];
            // check value both sides
            if(leftSum == rightSum){
                return i;
            }
            // after value not match then store the left update value for further check
            leftSum += nums[i];
        }
        return -1;
    }
}