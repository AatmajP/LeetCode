class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r=matrix.length;
        int c=matrix[0].length;
        int low=0;
        int high=r*c-1;
       
        while(low<=high){
            int m=low+(high-low)/2;
            int ro=m/c;
            int co=m%c;
             int val=matrix[ro][co];
             if(val==target) return true;
             else if(val<target) low=m+1;
             else high=m-1;
        }
        return false;
    }
}