class Solution {
    public boolean isPalindrome(String s) {
        String formatted = s.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase();
        return formatted.equals(new StringBuilder(formatted).reverse().toString());
    }
}
