
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        
        int without = 0;
        int with = 0;

        for (int j = 0; j < t.length(); j++) {

            if (with < n && s.charAt(with) == t.charAt(j)) {
                with++;
            }

            with = Math.max(with, without + 1);

            if (without < n && s.charAt(without) == t.charAt(j)) {
                without++;
            }

            if (with >= n) {
                return true;
            }
        }

        return false;
    }
}