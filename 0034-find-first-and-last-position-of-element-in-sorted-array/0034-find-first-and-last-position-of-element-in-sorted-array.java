class Solution {
    public int[] searchRange(int[] nums, int target) {
        int f = lower(nums, target);
        if (f == nums.length || nums[f] != target) {
            return new int[]{-1, -1};
        }
        int l = upper(nums, target) - 1;
        return new int[]{f, l};
    }

    int lower(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] >= target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    int upper(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}