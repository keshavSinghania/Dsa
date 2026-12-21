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
    public TreeNode bstFromPreorder(int[] preorder) {
        if(preorder.length == 0) return null;
        TreeNode ans = new TreeNode(preorder[0]);

        for(int i = 1; i < preorder.length; i++){
            ans = putMe(preorder[i], ans);
        }
        return ans;
    }
    //function which will be putting each node perfectly into a binary search tree
    public TreeNode putMe(int value, TreeNode root){
        if(root == null){
            return new TreeNode(value);
        }
        if(root.val > value){
            root.left = putMe(value, root.left);
        }else{
            root.right = putMe(value, root.right);
        }
        return root;
    }
}