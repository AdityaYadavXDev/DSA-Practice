class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        // check array is less than 3 and if is null so return it same 
        if(nums == null || nums.length < 3) return new ArrayList<>();

        // Sort the Array to find triplete
        Arrays.sort(nums);

        // create a hashset to store unique value
        Set<List<Integer>> result = new HashSet<>();

        // After Sort the Array then we get a triplete in not
        // Now Fix First postion then check all possible element present in otherwise move next postion
        for(int i = 0; i < nums.length-2; i++){

            // we use Left and right  pointer
            int left = i+1;
            int right = nums.length - 1;

            while(left < right){
                
                // Add three sum and check possiblity 
                int sum = nums[i] + nums[left] + nums[right];

                if(sum == 0){
                    result.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    // then move left & right
                    left++;
                    right--;
                }else if(sum < 0){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        return new ArrayList<>(result);
    }
}