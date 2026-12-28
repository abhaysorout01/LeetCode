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
class BSTIterator {
    List<Integer> list = new ArrayList<>();
    int i = 0;
    public BSTIterator(TreeNode root) {
        store(root,list);
    }
    public void store(TreeNode root,List<Integer> list) {
        if(root == null) return;
        store(root.left,list);
        list.add(root.val);
        store(root.right,list);
    }
    
    public int next() {
        return list.get(i++);
    }
    
    public boolean hasNext() {
        return i < list.size();
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */