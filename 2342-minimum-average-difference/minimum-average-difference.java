class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n + 1];
        prefixSum[0] = 0;
        for (int i=1;i<n+1;i++) {
            prefixSum[i] = prefixSum[i-1]+nums[i-1];
        }
        long min = Integer.MAX_VALUE;
        int ans = 0;
        for (int i = 1; i < n; i++) {
            long Lval = prefixSum[i] / i;
            long Rval = (prefixSum[n] - prefixSum[i]) / (n - i);
            long curr = Math.abs(Lval - Rval);
            if (curr < min) {
                min = curr;
                ans = i - 1;
            }
        }
        if(prefixSum[n]/n<min) ans = n-1;
        return ans;
    }
}