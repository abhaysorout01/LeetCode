class Solution {
    public long maxProduct(int[] nums) {
        long max = Integer.MIN_VALUE;
        long max2 = Integer.MIN_VALUE;
        long max3 = Integer.MIN_VALUE;
        for(int i = 0;i < nums.length;i++) {
            if(nums[i] < 0) nums[i] = -nums[i];
            if(max < nums[i]) {
                max3 = max2;
                max2 = max;
                max = nums[i];
            } else if(max2 < nums[i]) {
                max3 = max2;
                max2 = nums[i];
            } else if(max3 < nums[i]) {
                max3 = nums[i];
            }
        }
        if(max2 == 0 && max3 == 0) return 0;
        long x = (long)(max * max2 * max3);
        return Math.max((long)(max * max2 * (long)100000),(long) x);
    }
}