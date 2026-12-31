class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long max = 0, sum = 0;
        int dups = 0;
        Map<Integer, Integer> map = new HashMap<>();

        // pehli window
        for (int i = 0; i < k; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            if (map.get(nums[i]) > 1){
                dups++;
            }
            sum += nums[i];
        }
        if (dups == 0)
            max = sum;

        // window slide
        for (int j = k; j < nums.length; j++) {
            int add = nums[j];
            int remove = nums[j - k];

            map.put(add, map.getOrDefault(add, 0) + 1);

            if (map.get(add) > 1){
                dups++;
            }
            sum += add;

            if (map.get(remove) > 1){
                dups--;
            }
            map.put(remove, map.get(remove) - 1);
            sum -= remove;

            if (dups == 0){
                max = Math.max(max, sum);
            }
        }
        return max;
    }
}