class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int begin = 0;
        int end = numbers.length - 1;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[begin] + numbers[end] > target) {
                end--;
            }
            if (numbers[begin] + numbers[end] < target) {
                begin++;
            }
        }

        return new int[] {begin + 1, end + 1};
    }
}
