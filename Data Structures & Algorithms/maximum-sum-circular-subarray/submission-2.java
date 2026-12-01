class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxSum = nums[0];
        int minSum = nums[0];
        int runningSum = 0;
        int minRunningSum = 0;
        int total = 0;
        for(int i = 0; i < nums.length; i++) {
            total += nums[i];
        }
        for(int i = 0; i < nums.length; i++) {
            runningSum = Math.max(runningSum + nums[i], nums[i]);
            maxSum = Math.max(maxSum, runningSum);

            minRunningSum = Math.min(minRunningSum + nums[i], nums[i]);
            minSum = Math.min(minSum, minRunningSum);
        }
        if (maxSum < 0) {
            return maxSum;
        }
        return Math.max(maxSum, total-minSum);
    }
}