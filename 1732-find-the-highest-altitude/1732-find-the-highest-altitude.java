class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int highest = Math.max(0, gain[0]);
        for (int i = 1; i < n; i++) {
            gain[i] = gain[i - 1] + gain[i];
            if (gain[i] >= highest) {
                highest = gain[i];
            }
        }
        return highest;

        // int n = gain.length;
        // int highest = 0;

        // for (int i = 0; i < n; i++) {
        //     int altitude = 0;

        //     for (int j = 0; j <= i; j++) {
        //         altitude += gain[j];
        //     }

        //     if (altitude > highest) {
        //         highest = altitude;
        //     }
        // }

        // return highest;
    }
}