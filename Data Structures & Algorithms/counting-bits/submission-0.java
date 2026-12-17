class Solution {
    public int[] countBits(int n) {
        int[] output = new int[n + 1];
        int[] interval = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            interval[i] = i;
        }

        for (int i = 0; i < interval.length; i++) {
            output[i] = Integer.bitCount(interval[i]);
        }

        return output;
    }
}
