
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int a = 0;
        int b = 0;

        for (int i = 0; i < t.length(); i++) {

            char ch = t.charAt(i);

            if (b < s.length() && s.charAt(b) == ch) {
                b++;
            }
            else if (b == a && b < s.length()) {
                b++;
            }

            if (a < s.length() && s.charAt(a) == ch) {
                a++;
            }
        }

        return b == s.length();
    }
}
