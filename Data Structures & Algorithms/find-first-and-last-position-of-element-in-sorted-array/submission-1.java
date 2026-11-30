class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int start = findIdx(nums, target);
        if (start == nums.length || nums[start] != target) {
            return new int[]{-1, -1};
        }
        int end = findIdx(nums, target+1) -1;

        return new int[]{start, end};
    }

    private int findIdx(int[] nums, int target) {
        int start = 0; int end = nums.length;
        while(start < end) {
            int mid = start + (end - start)/2;
            if (nums[mid] < target) {
                start = mid + 1;  // mid is too small; skip it.
            } else {
                end = mid;        // mid could be the first match; look left.
            }
        }
        return start;
    }
}