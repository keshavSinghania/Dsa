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
    int preIndex = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        //hashmap to map our inorder value with index (so that can easily identify left and right elements quickly)

        //value map to the index (give value and get the index)
        HashMap<Integer, Integer> inorderIndexMap = new HashMap<>();
        for(int i = 0; i < inorder.length; i++){
            inorderIndexMap.put(inorder[i], i);
        }

        TreeNode finalTree = null;
        return makeTree(preorder, inorderIndexMap, finalTree, 0, preorder.length - 1);
    }
    //function to make final tree
    // args
    //our inorderIndexMap
    // current root node
    // all the left node
    // all the right node
    // task is to assign root and call again function to build left and right after finding there left and right

    public TreeNode makeTree(int[] preorder, HashMap<Integer, Integer> inorderIndexMap, TreeNode finalTree, int inStart, int inEnd){

        //put our correct node to our final tree
        if(inStart > inEnd){
            return null;
        }
        finalTree = new TreeNode(preorder[preIndex]);
        int mid = inorderIndexMap.get(preorder[preIndex]);
        preIndex++;

        //now we have to find the another root of both of left side and of right side

        //LEFT
        finalTree.left = makeTree(preorder, inorderIndexMap, finalTree, inStart, mid - 1);

        finalTree.right = makeTree(preorder, inorderIndexMap, finalTree, mid + 1, inEnd);

        return finalTree;
    }
}