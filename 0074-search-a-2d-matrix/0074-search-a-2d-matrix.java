class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r = matrix.length;       // Total rows
        int c = matrix[0].length;    // Total columns
        
        // 2D matrix ko ek sorted 1D array ki tarah treat kar rahe hain
        int low = 0;
        int high = r * c - 1;
        
        while (low <= high) {
            int m = low + (high - low) / 2; // Overflow se bachne ke liye mid aise nikalte hain
            
            // 1D index (m) ko wapas 2D row aur column mein convert karo
            int ro = m / c;
            int co = m % c;
            int val = matrix[ro][co];
            
            if (val == target) return true;        // Target mil gaya
            else if (val < target) low = m + 1;    // Target bada hai, right half mein dhundho
            else high = m - 1;                     // Target chhota hai, left half mein dhundho
        }
        
        return false; // Poori matrix mein target nahi mila
    }
}