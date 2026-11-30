class Solution {
    public List<List<Integer>> findMissingRanges(int[] nums, int lower, int upper) {
        int len = nums.length;

        if(len < 1) {
            return Arrays.asList(Arrays.asList(lower, upper));
        }
        List<List<Integer>> missingRanges = new ArrayList<>();

        if(nums[0] > lower) {
            missingRanges.add(Arrays.asList(lower, nums[0] -1));
        }
        for(int i = 0; i < len -1; i++) {
            if(nums[i+1] == nums[i] + 1) {
                continue;
            } else {
                missingRanges.add(Arrays.asList(nums[i] + 1, nums[i+1] -1));
            }
        }

        if(nums[len -1] < upper) {
            missingRanges.add(Arrays.asList(nums[len -1] + 1, upper));
        }

        return missingRanges;
    }
}
