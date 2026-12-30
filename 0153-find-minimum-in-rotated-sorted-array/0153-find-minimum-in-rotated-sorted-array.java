class Solution {
    public int findMin(int[] nums) {

        int left = 0;
        int r = nums.length - 1;

        while (left < r) {

            int m = left + (r - left) / 2;

            if (nums[m] > nums[r]) {
                left = m + 1;
            } else {
                r = m;
            }
        }

        return nums[left];
    }
}