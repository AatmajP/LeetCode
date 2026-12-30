class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        // Jab tak search window mein 1 se zyada elements hain, binary search chalao
        while (left < right) {
            int mid = left + (right - left) / 2; // Overflow se bachne ke liye aise likhte hain

            // Agar mid wala element right se bada hai, matlab minimum right half mein hoga
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                // Warna minimum mid pe ho sakta hai ya left side mein
                right = mid;
            }
        }

        // Loop khatam hone pe left aur right dono sabse chote element (minimum) pe honge
        return nums[left];
    }
}