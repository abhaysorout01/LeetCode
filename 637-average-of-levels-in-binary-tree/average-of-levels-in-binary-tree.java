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
    public List<Double> averageOfLevels(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        List<Double> list = new ArrayList<>();
        int x = 0;
        long sum = 0;
        while(!q.isEmpty()) {
            TreeNode temp = q.remove();
            if(temp == null) {
                list.add((double) sum / x);
                sum = 0;
                x = 0;
                if(q.isEmpty()) break;
                q.add(null);
            }
            else {
                if(temp.left != null) q.add(temp.left);
                if(temp.right != null) q.add(temp.right);
                sum += temp.val;
                x++;
            }
        }
        return list;
    }
}