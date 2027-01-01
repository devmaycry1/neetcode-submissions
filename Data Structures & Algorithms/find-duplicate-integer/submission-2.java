class Solution {
    public int findDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int res = 0;

        for(int i = 0; i < nums.length; i++){
            if(!seen.add(nums[i])){
                res = nums[i];
                return res;
            }
            seen.add(nums[i]);
        }
        return res;   
    }
}
