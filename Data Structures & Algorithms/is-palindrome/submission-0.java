class Solution {
    public boolean isPalindrome(String s) {
        String formated = s.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase();
        String inverted = new StringBuilder(formated).reverse().toString();

        if (formated.equals(inverted)) {
            return true;
        } else {
            return false;
        }
    }
}
