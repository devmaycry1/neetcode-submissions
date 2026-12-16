class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int currSequence = 1;
        int bigSequence = 1;

        if (nums.length == 0)
            return 0;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i + 1] == nums[i]) {
                continue;
            }

            if (nums[i + 1] == nums[i] + 1) {
                currSequence++;
                bigSequence = Math.max(bigSequence, currSequence);
            } else {
                currSequence = 1;
            }
        }

        return bigSequence;
    }
}
