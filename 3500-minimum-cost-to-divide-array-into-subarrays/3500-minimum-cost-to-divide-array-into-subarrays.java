class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] S = new long[n + 1]; // Prefix sums of nums
        long[] C = new long[n + 1]; // Prefix sums of cost

        for (int i = 0; i < n; i++) {
            S[i + 1] = S[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        // dp[i] = min cost to partition the first i elements (including upfront k contributions)
        long[] dp = new long[n + 1];
        dp[0] = 0;

        // Monotonic queue maintaining the lower convex hull of points P_j = (C[j], dp[j])
        int[] q = new int[n + 1];
        int head = 0, tail = 0;
        q[tail++] = 0;

        for (int i = 1; i <= n; i++) {
            long slope = S[i] + k;

            // Pop front points whose connecting slope is <= current query slope
            while (head + 1 < tail) {
                int j1 = q[head];
                int j2 = q[head + 1];
                if (dp[j2] - dp[j1] <= slope * (C[j2] - C[j1])) {
                    head++;
                } else {
                    break;
                }
            }

            int bestJ = q[head];
            dp[i] = dp[bestJ] + S[i] * (C[i] - C[bestJ]) + (long) k * (C[n] - C[bestJ]);

            // Maintain lower convex hull by removing non-convex points from the back
            while (head + 1 < tail) {
                int j1 = q[tail - 2];
                int j2 = q[tail - 1];
                // Compare slopes: (dp[j2] - dp[j1]) / (C[j2] - C[j1]) >= (dp[i] - dp[j2]) / (C[i] - C[j2])
                if ((dp[j2] - dp[j1]) * (C[i] - C[j2]) >= (dp[i] - dp[j2]) * (C[j2] - C[j1])) {
                    tail--;
                } else {
                    break;
                }
            }

            q[tail++] = i;
        }

        return dp[n];
    }
}