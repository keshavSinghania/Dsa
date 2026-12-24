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
    public void recoverTree(TreeNode root) {
        //first of all traversing tree and storing things into arraylist
        ArrayList<TreeNode> list = new ArrayList<>();
        traverse(root, list);

        //now we have all the nodes as a reference into our array list
        TreeNode first = null;
        TreeNode second = null;

        for(int i = 0; i < list.size() - 1; i++){
            if(list.get(i).val > list.get(i + 1).val){
                if(first == null){
                    first = list.get(i);
                }
                second = list.get(i + 1);
            }
        }

        //swapping the value of node not the node
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }
    public void traverse(TreeNode root, ArrayList<TreeNode> list){
        if(root == null) return;
        traverse(root.left, list);
        list.add(root);
        traverse(root.right, list);
    }
}