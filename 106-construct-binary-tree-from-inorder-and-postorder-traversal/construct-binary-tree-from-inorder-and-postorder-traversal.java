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
    int i = 0;
    public TreeNode build(int[] postorder,int st,int end,HashMap<Integer,Integer> map) {
        if(st > end) return null;
        int val = postorder[postorder.length-1-i++];
        int mid = map.get(val);
        TreeNode root = new TreeNode(val);
        root.right = build(postorder,mid + 1,end,map);
        root.left = build(postorder,st,mid - 1,map);
        return root;
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(i = 0;i < inorder.length;i++) map.put(inorder[i],i);
        i = 0;
        return build(postorder,0,inorder.length - 1,map);
    }
}