class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        // 'res' mein saare final root-to-leaf paths store honge
        List<String> res = new ArrayList<>();
        // 'path' current branch ke nodes ka track rakhega
        List<String> path = new ArrayList<>();
        
        // DFS traversal start kar rahe hain
        dfs(root, path, res);
        
        // Final result list return karna zaroori hai
        return res;
    }

    private void dfs(TreeNode root, List<String> path, List<String> res) {
        // Base case: agar node null hai toh wapas jao
        if (root == null) return;

        // Current node ki value ko path mein add karo
        path.add(String.valueOf(root.val));

        // Agar yeh leaf node hai (left aur right dono null hain)
        if (root.left == null && root.right == null) {
            // Path ke elements ko "->" se join karke result mein daal do
            res.add(String.join("->", path));
        } else {
            // Left aur right subtree mein aage badho
            dfs(root.left, path, res);
            dfs(root.right, path, res);
        }

        // Backtrack: is node se nikalne ke baad ise path se hatao taaki doosri branches clean rahein
        path.remove(path.size() - 1);
    }
}