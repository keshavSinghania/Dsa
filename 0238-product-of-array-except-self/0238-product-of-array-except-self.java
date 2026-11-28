class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];
        prefix[0] = 1;

        suffix[nums.length - 1] = 1;

        //loop to calculate the prefix sum and suffix sum
        for(int i = 1; i < nums.length; i++){
            prefix[i] = prefix[i - 1] * nums[i - 1];
            suffix[nums.length - 1 - i] = suffix[nums.length - i] * nums[nums.length - i];
        }

        //loop to find the final ans
        int[] ans = new int[nums.length];

        for(int i = 0; i < nums.length; i++){
            ans[i] = prefix[i] * suffix[i];
        }
        return ans;
    }
}