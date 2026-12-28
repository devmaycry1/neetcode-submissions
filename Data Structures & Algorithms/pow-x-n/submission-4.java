class Solution {
    public double myPow(double x, int n) {
        if (x == 0) {
            return 0;
        }
        
        if (n == 0) {
            return 1;
        }

        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }

        double res = 1.0;
        while (exp > 0) {
            if (exp % 2 == 1) {
                res *= x;
            }
            x *= x;
            exp /= 2;
        }

        return res;
    }
}
