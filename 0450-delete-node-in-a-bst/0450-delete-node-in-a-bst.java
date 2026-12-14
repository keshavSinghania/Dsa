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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return root;
        return deleteMe(root, key);
    }

    //fucntion to delete node
    public TreeNode deleteMe(TreeNode root, int key){
        if(root == null) return null;

        if(key < root.val){
            root.left = deleteMe(root.left, key);
        }else if(key > root.val){
            root.right = deleteMe(root.right, key);
        }else{
            if(root.left == null && root.right == null){
                return null;
            }else if(root.right == null){
                return root.left;
            }else if(root.left == null){
                return root.right;
            }else{
                //move left,s rightmost node and replace it
                TreeNode temp = root.left;
                while(temp.right != null){
                    temp = temp.right;
                }
                root.val = temp.val;
                root.left = deleteMe(root.left, temp.val);
            }
        }
        return root;
    }
}