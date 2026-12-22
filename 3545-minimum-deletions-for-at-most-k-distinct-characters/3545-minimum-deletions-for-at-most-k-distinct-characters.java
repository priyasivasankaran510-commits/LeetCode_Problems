class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Sort frequencies ascending so the least frequent characters are first
        Arrays.sort(freq);

        int deletions = 0;
        // Keep the top k largest frequencies; delete everything in the first (26 - k) slots
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}