class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int count = 0;
        for (int i = 0; i < n - k + 1; i++) {
            // use for calculate each iteration total sum
            int sum = 0;
            for (int j = i; j < i + k; j++) {
                sum += arr[j];
            }
            // use for find avg of each Subarray in give array 
            double avg = (double) sum / k;
            // compare avg > threshold then count it 
            if (avg >= threshold) {
                count++;
            }
        }
        return count;
    }
}