
class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int minCap = 0; //find minimum capcity of given array
        int sum = 0;    //calculate the array of sum is maximium capacity 

        for(int maxValue : weights) {
            sum += maxValue;    //sum of array
            minCap = Math.max(minCap, maxValue);    //is fin the max element in array which use for minimum capcity
        }
        // use binary search tree to find which capcity suitable for these days
        int low = minCap; 
        int high = sum;
        int ans = 0;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(isPossible(weights, days, mid)) {    //we create a function to check sum of array element and compare the days, if match condition the store in ans & check only left side array move -- 1,2,3,4,5
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;  // otherwise right side move
            }
        }

        return ans; //return capacity which meets.
    }

    public static boolean isPossible(int[] weights, int days, int mid) {

        int d = 1;
        int sum = 0;

        for(int i = 0; i < weights.length; i++) {

            sum += weights[i];

            if(sum > mid) {
                d++;
                sum = weights[i];
            }
        }

        return d <= days;
    }
}
