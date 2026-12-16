class Solution {
    public int climbStairs(int n) {
        int oneStep = 1;
        int twoStep = 2;

        if (n == 1 || n == 2) {
            return n;
        }

        for (int i = 3; i <= n; i++) {
            int curr = oneStep + twoStep;
            oneStep = twoStep;
            twoStep = curr;
        }

        return twoStep;
    }
}
