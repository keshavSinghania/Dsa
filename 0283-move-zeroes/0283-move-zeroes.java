class Solution {
    public void moveZeroes(int[] nums) {
        int ptr2 = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0){
                //find the next non zero and then replace it with that
                ptr2 = i;
                while(ptr2 < nums.length && nums[ptr2] == 0){
                    ptr2++;
                }
                if(ptr2 == nums.length){
                    break;
                }
                nums[i] = nums[ptr2];
                nums[ptr2] = 0;
            }
        }
        return;
    }
}