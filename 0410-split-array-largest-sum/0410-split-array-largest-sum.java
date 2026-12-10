class Solution {
    public int splitArray(int[] nums, int k) {
        int l = 0;
        int h = 0;
        for (int num : nums) {
            l = Math.max(l, num);
            h += num;
        }
        int res = h;
        while (l <= h) {
            int m = l + (h - l) / 2; 
            if (isPossible(nums, k, m)) {
                res = m;
                h = m - 1;
            } else {
                l = m + 1;
            }
        }
        return res;
    }
    private boolean isPossible(int[] nums, int k, int barrier) {
        int subarrays = 1;
        int currentSum = 0;
        for (int num : nums) {
            if (currentSum + num > barrier) {
                subarrays++;
                currentSum = num;
                if (subarrays > k) {
                    return false; 
                }
            } else {
                currentSum += num;
            }
        }
        return true;
    }
}