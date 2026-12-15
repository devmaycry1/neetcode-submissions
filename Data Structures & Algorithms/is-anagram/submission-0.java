class Solution {
    public boolean isAnagram(String s, String t) {
        char[] ct = t.toCharArray();
        char[] cs = s.toCharArray();

        Arrays.sort(ct);
        Arrays.sort(cs);

        if (Arrays.equals(ct, cs)) {
            return true;
        }

        return false;
    }
}
