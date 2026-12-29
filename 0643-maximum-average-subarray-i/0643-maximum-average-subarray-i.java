class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        int i =0;
        int j;
        int n = nums.length;
        // we create a first window size start se k takk ka window size 
        for(j = 0; j<k; j++){
            sum += nums[j];
        }
        double maxAvg = (double) sum /k;
        // their sliding window use to calculate maximum avg add right and  remove left element 
        while(j < n){
            sum += nums[j];
            sum -= nums[i];
            double avg = (double)sum /k;
            maxAvg = Math.max(maxAvg, avg);
            i++;
            j++;
        }
        return maxAvg;
    }
}