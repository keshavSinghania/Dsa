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
    public TreeNode searchBST(TreeNode root, int val) {
        return findNode(root, val);
    }
    //fucntion to find val and return tree
    public TreeNode findNode(TreeNode root, int val){
        if(root == null) return null;
        if(root.val == val){
            return root;
        }
        TreeNode left = findNode(root.left, val);
        if(left != null) return left;

        return findNode(root.right, val);
    }
}