class Solution {
    public int findMin(int[] nums) {
        int l=nums[0];
        
        for(int i=1;i<nums.length;i++){
            if(nums[i]<l){
                l=nums[i];
               // break;
            }
           // i++;
            
        }
        return l;

        
    }
}