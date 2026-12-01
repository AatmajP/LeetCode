/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int count=0;
    public int pathSum(TreeNode root, int targetSum) {
        HashMap<Long,Integer> map=new HashMap<>();
        map.put(0L,1);
        dfs(root,0L,targetSum,map);
        return count;
    }
    void dfs(TreeNode root,Long curr,int targetSum,HashMap<Long,Integer> map){
        if(root==null) return ;
        curr+=root.val;
        count+=map.getOrDefault(curr-targetSum,0);
        map.put(curr,map.getOrDefault(curr,0)+1);
        dfs(root.left,curr,targetSum,map);
        dfs(root.right,curr,targetSum,map);
        map.put(curr,map.get(curr)-1);
    }
}