class Solution {
    public long maxProduct(int[] nums) {
        long n1 = 0, n2 = 0;
        for (int x : nums) {
            long v = Math.abs((long)x);
            if (v > n1) {
                n2 = n1;
                n1 = v;
            } else if (v > n2) {
                n2 = v;
            }
        }
        return n1 * n2 * 100000L;
    }
}