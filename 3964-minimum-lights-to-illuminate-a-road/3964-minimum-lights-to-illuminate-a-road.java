class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark all positions already illuminated by existing working bulbs using a difference array
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        // 2. Sweep left-to-right and greedily cover each dark position
        int active = 0;
        int added = 0;
        int i = 0;

        while (i < n) {
            active += diff[i];
            if (active > 0) {
                i++;
            } else {
                // Position i is dark. Place a new bulb at i + 1 to cover [i, i + 1, i + 2]
                added++;
                // Advance active coverage across the newly skipped positions [i+1, i+2]
                if (i + 1 < n) active += diff[i + 1];
                if (i + 2 < n) active += diff[i + 2];
                i += 3;
            }
        }

        return added;
    }
}