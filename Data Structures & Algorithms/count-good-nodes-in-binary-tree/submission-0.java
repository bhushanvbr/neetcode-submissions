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
    int countGoodNode;
    public int goodNodes(TreeNode root) {
        
        countGoodNode = 0;
        dfs(root, root.val);
        return countGoodNode;
    }

    private void dfs(TreeNode node, int maxSoFar){
        if(node == null) return;
        if(node.val >= maxSoFar) {
            countGoodNode ++;
            maxSoFar = node.val;
        }
        dfs(node.left, maxSoFar);
        dfs(node.right, maxSoFar);

    }
}
