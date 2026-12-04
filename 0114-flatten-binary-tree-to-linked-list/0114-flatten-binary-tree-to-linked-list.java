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
    public void flatten(TreeNode root) {
        List<TreeNode> list = new ArrayList<>();
        storeToList(root, list);
        
        //traverse our list and update our tree
        for(int i = 0; i < list.size(); i++){
            list.get(i).left = null;
            if(i < list.size() - 1){
                list.get(i).right = list.get(i + 1);
            }else{
                list.get(i).right = null;
            }
        }
    }
    //fucntion to traverse pre order traversal and store in the list
    public void storeToList(TreeNode root, List<TreeNode> list){
        if(root == null) return;

        list.add(root);
        storeToList(root.left, list);
        storeToList(root.right, list);
    }
}