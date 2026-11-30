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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        // DFS se saare valid root-to-leaf paths dhoondho
        dfs(root, targetSum, path, result);
        return result;
    }

    private void dfs(TreeNode root, int targetSum, List<Integer> path, List<List<Integer>> result) {
        // Agar node null hai toh aage kuch nahi karna
        if (root == null) {
            return;
        }

        // Current node ko current path mein add karo
        path.add(root.val);

        // Agar leaf node hai aur remaining targetSum current node ki value ke barabar hai,
        // toh path ki ek nayi copy (snapshot) result mein daal do
        if (root.left == null && root.right == null && targetSum == root.val) {
            result.add(new ArrayList<>(path));
        }

        // Left aur right subtrees mein bacha hua sum le kar recursion chalao
       
        dfs(root.left, targetSum-root.val, path, result);
        dfs(root.right, targetSum-root.val, path, result);

        // Backtrack: dusri branch explore karne se pehle current node ko path se hatao
        path.remove(path.size() - 1);
    }
}