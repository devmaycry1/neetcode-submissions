class Solution {
    public int findDuplicate(int[] nums) {
        Arrays.sort(nums);
        int result = 0;
        int i = 0, j = i + 1;

        while(i < j && j < nums.length){
            if(nums[i] == nums[j]){
                result = nums[i];
            }
            i++;
            j++;
        }

        return result;
    }
}
