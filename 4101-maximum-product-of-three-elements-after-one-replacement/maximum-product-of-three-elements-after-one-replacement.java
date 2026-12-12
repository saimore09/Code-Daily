class Solution {
    public long maxProduct(int[] nums) {
        long max = 0;
        long max2 = 0;

        for (int i = 0; i < nums.length; i++) {
            long val = Math.abs((long) nums[i]);

            if (val > max) {
                max2 = max;
                max = val;
            } else if (val > max2) {
                max2 = val;
            }
        }

        return max * max2 * 100000;
    }
}