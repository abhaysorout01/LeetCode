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
    public void path(TreeNode root, int sum, int targetSum, List<List<Integer>> list, List<Integer> temp) {
        if (root == null)
            return;
        sum += root.val;
        temp.add(root.val);
        if (root.right == null && root.left == null) {
            if (sum == targetSum) {
                list.add(new ArrayList<>(temp));
            }
        } else {
            path(root.left, sum, targetSum, list, temp);
            path(root.right, sum, targetSum, list, temp);
        }
        temp.remove(temp.size() - 1);
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        path(root, 0, targetSum, list, temp);
        return list;
    }
}