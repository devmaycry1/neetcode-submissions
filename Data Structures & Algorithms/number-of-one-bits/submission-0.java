class Solution {
    public int hammingWeight(int n) {
        String nBinary = Integer.toBinaryString(n);
        int counter = 0;

        for (int i = 0; i < nBinary.length(); i++) {
            int digit = Character.getNumericValue(nBinary.charAt(i));
            if (digit == 1) {
                counter++;
            }
        }

        return counter;
    }
}
