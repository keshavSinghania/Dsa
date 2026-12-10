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
    int postIdx = 0;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        postIdx = inorder.length - 1;
        //first using hashmap to map the index of inorder
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }

        TreeNode finalTree = null;

        return makeTree(finalTree, postorder, map, 0, postorder.length - 1);
    }

    //function to build tree 
    public TreeNode makeTree(TreeNode finalTree, int[] postorder, HashMap<Integer,Integer> map, int inStart, int inEnd){
        if(inStart > inEnd){
            return null;
        }
        finalTree = new TreeNode(postorder[postIdx]);

        int mid = map.get(postorder[postIdx]);
        postIdx--;
        //RIGHT SIDE
        finalTree.right = makeTree(finalTree, postorder, map, mid + 1, inEnd);

        // LEFT SIDE
        finalTree.left = makeTree(finalTree, postorder, map, inStart, mid - 1);

        return finalTree;
    }
}