class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int highest = Math.max(0, gain[0]);
        for(int i = 1; i < n; i++){
            gain[i] = gain[i - 1] + gain[i];
            if(gain[i] >= highest){
                highest = gain[i];
            }
        }
        return highest;
    }
}