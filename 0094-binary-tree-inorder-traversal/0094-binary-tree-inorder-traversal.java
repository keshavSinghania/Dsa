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
    public List<Integer> inorderTraversal(TreeNode root) {
        //USING MORRIS TRAVERSAL THAT IS NOT SPACE COMPLEXITY
        List<Integer> ans = new ArrayList<>();

        while(root != null){
            if(root.left == null){
                ans.add(root.val);
                root = root.right;
            }else{
                //now if exists
                TreeNode curr = root.left;
                //check if already traversed or not

                //To check it first traverse to the right most part of curr
                while(curr.right != null && curr.right != root){
                    curr = curr.right;
                }

                //now if right most part point to root (that means already traversed) so , break link , add to the ans and move back to root
                if(curr.right == root){
                    curr.right = null;
                    ans.add(root.val);
                    root = root.right;
                }else{
                    //in this case simply point it to the root 
                    curr.right = root;
                    root = root.left;
                }
            }
        }
        return ans;
    }
}