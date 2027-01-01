class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int mx=0;
        int count=0;
        for(int i:nums){
            if(i==1) count++;
            else count=0;
            mx=Math.max(count,mx);
        }
        return mx;
    }
}