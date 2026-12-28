class Solution {
    public int search(int[] nums, int target) {
        int l = 0; // Left pointer (array ki shuruat)
        int h = nums.length - 1; // Right pointer (array ka end)

        while (l <= h) {
            // Mid index nikalna (overflow se bachne ke liye yeh formula use karte hain)
            int m = l + (h - l) / 2;

            // Agar target mid par hi mil gaya toh index return kar do
            if (nums[m] == target) {
                return m;
            }

            // Check karo ki kya left half sorted hai
            if (nums[l] <= nums[m]) {
                // Agar target sorted left half ki range mein hai
                if (target >= nums[l] && target < nums[m]) {
                    h = m - 1; // Left side mein dhoondho (pehle 'high' tha)
                } else {
                    l = m + 1; // Nahi toh right side mein jao
                }
            } 
            // Warna right half definitely sorted hoga
            else {
                // Agar target sorted right half ki range mein hai
                if (target > nums[m] && target <= nums[h]) {
                    l = m + 1; // Right side mein dhoondho
                } else {
                    h = m - 1; // Nahi toh left side mein jao
                }
            }
        }

        // Agar loop khatam hone tak target nahi mila toh -1 return karo
        return -1;
    }
}