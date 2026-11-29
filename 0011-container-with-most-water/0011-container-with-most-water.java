class Solution {
    public int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;

        while(left < right){
            int width = right - left;
            if(height[left] > height[right]){
                int area = width * height[right];
                maxArea = Math.max(area, maxArea);
                right--;
            }else{
                int area = width * height[left];
                maxArea = Math.max(area, maxArea);
                left++;
            }
        }
        return maxArea;
    }
}