class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;

        int[] ans = new int[n];
        // initalize value on first index is 1;
        ans[0] = 1;
        // calculate the prefix 
        for(int i = 1; i < n; i++){
            ans[i] = ans[i - 1] * nums[i - 1];
        }

        // calculate suffix and also find product except itself
        int suffix  = 1;
        for(int j = n-1; j>=0; j--){
            // its calculate the product in reverse
            ans[j] = suffix * ans[j];
            // its use for change the suffix 
            suffix = suffix * nums[j];
        }
        return ans;



        // BruteForce Approach
        // int n = nums.length;
        // int[] ans = new int[n];

        // for( int i = 0; i < n; i++){
        //     int prod = 1;
        //     for(int j =0; j < n; j++){
        //         if(i == j){
        //             continue;
        //         }else{
        //             prod *= nums[j];
        //         }
        //         ans[i] = prod;
        //     }
        // }
        // return ans;
    }
}