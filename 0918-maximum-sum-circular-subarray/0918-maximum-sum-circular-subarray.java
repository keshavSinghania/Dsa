class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        //finding the total sum
        int totalSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            totalSum += nums[i];
        }

        //findind the min sum using kadans algo
        int minSum = 0;
        int currSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currSum = Math.min(nums[i], currSum + nums[i]);
            minSum = Math.min(currSum, minSum);
        }
        // finding the max sum using kadans algo
        currSum = nums[0];
        int maxSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currSum = Math.max(nums[i], currSum + nums[i]);
            maxSum = Math.max(currSum, maxSum);
        }

        if (maxSum < 0) {
            return maxSum;
        }
        //final ans will be , Total sum - maximum min sum
        return Math.max(totalSum - minSum, maxSum);
    }
}