class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);

        long totalAppeal = 0;
        long currentSum = 0; // Sum of appeals of all substrings ending at index i

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            // Adding s[i] increases the appeal of every substring starting after its last occurrence
            currentSum += i - lastPos[c];
            totalAppeal += currentSum;
            lastPos[c] = i;
        }

        return totalAppeal;
    }
}