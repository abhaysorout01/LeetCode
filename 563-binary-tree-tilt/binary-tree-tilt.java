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
    public int sum(TreeNode root, int[] ans) {
        if(root == null) return 0;
        if(root.left == null && root.right == null) {
            return root.val;
        }
        int left = sum(root.left,ans);
        int right = sum(root.right,ans);
        int sum = root.val + left + right;
        ans[0] += Math.abs(left - right);
        return sum;
    }
    public int findTilt(TreeNode root) {
        int[] ans = {0};
        sum(root,ans);
        return ans[0];
    }
}