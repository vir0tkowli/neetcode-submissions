class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length -1;
        int water = 0;

        int leftMax = height[0];
        int rightMax = height[height.length -1];
        while(left < right) {
            if(height[left] > height[right]) {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
            } else {
                left++;
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
            }
        }

        return water;
    }
}
