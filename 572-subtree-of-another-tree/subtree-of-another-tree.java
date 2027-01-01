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
    public boolean check(TreeNode root,TreeNode subRoot) {
        if(root == null) return subRoot == null;
        if(subRoot == null) return root == null;
        if(root.val != subRoot.val) return false;
        return check(root.left,subRoot.left) && check(root.right,subRoot.right);
    }
    public boolean inorder(TreeNode root,TreeNode subRoot) {
        if(root == null) return subRoot == null;
        if(root.val == subRoot.val) {
            if(check(root,subRoot)) return true;
        }
        return inorder(root.left,subRoot) || inorder(root.right,subRoot);

    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        return inorder(root,subRoot);
    }
}