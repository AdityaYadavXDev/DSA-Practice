
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;

        for (int i = 0; i < piles.length; i++) {
            max = Math.max(max, piles[i]);
        }

        int low = 1;
        int high = max;

        while (low < high) {

            int mid = low + (high - low) / 2;

            int hours = 0;

            for (int i = 0; i < piles.length; i++) {
                hours += (piles[i] + mid - 1) / mid;
            }

            if (hours > h) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
