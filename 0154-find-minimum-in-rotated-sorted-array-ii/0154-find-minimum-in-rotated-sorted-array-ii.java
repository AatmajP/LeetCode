class Solution {
    public int findMin(int[] nums) {
        int l=nums[0];
        for(int i=0;i<nums.length;i++){
            if(nums[i]<l) l=nums[i];
        }
        return l;
    }
}