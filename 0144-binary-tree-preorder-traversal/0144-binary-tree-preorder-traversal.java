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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        while(root != null){

            //check if left exists
            if(root.left != null){
                //check if left is already traversed
                TreeNode curr = root.left;
                while(curr.right != null && curr.right != root){
                    curr = curr.right;
                }

                //if curr is traversed change root to right
                if(curr.right == root){
                    curr.right = null;
                    root = root.right;
                }else{
                    //connect end with root and move left
                    curr.right = root;
                    ans.add(root.val);
                    root = root.left;
                }
            }else{
                ans.add(root.val);
                root = root.right;
            }
        }
        return ans;
    }
}