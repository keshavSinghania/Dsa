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
    public boolean findTarget(TreeNode root, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        inorder(root, list);

        //now we have the list with sorted value in it(uisng two pointer)
        int ptr1 = 0;
        int ptr2 = list.size() - 1;

        while(ptr1 < ptr2){
            int sum = list.get(ptr1) + list.get(ptr2);
            if(sum == k) return true;
            if(sum < k){
                ptr1++;
            }else{
                ptr2--;
            }
        }
        return false;
    }
    //function to perform inorder traversal 
    public void inorder(TreeNode root, ArrayList<Integer> list){
        if(root == null) return;
        inorder(root.left, list);
        list.add(root.val);
        inorder(root.right, list);
    }
}