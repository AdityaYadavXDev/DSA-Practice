class Solution {
    public int pivotIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {

            // i ko pivot index maan kar check kar rahe hain
            // Har baar i ek naya index hoga jahan pivot ho sakta hai

            int rightsum = 0;

            // Pivot (i) ke agle index se array ke end tak jaayenge
            // Taaki pivot ke right side ke sabhi elements ka sum nikaal sake
            for (int j = i + 1; j < nums.length; j++) {
                rightsum += nums[j];
            }

            int leftsum = 0;

            // Array ke start se pivot (i) se pehle tak jaayenge
            // Taaki pivot ke left side ke sabhi elements ka sum nikaal sake
            // k < i rakha hai, taaki pivot element left sum mein include na ho
            for (int k = 0; k < i; k++) {
                leftsum += nums[k];
            }

            // Check kar rahe hain ki pivot ke left aur right side ka sum equal hai ya nahi
            if (leftsum == rightsum) {

                // Agar dono sum equal hain, toh pivot index mil gaya
                // Isliye index i ko return kar denge
                return i;
            }
        }

        // Agar poore array mein koi bhi pivot index nahi mila
        // Toh -1 return karenge
        return -1;
    }
}