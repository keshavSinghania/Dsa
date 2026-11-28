class Solution {
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 0;
        for(int i = 1; i < nums.length; i++){
            if(nums[i] == candidate){
                count++;
            }else{
                count--;
            }
            if(count < 0){
                count = 0;
                candidate = nums[i];
            }
        }
        return candidate;
    }
}