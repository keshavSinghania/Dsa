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
class BSTIterator {
    Stack<TreeNode> st = new Stack<>();
    boolean reverse;

    public BSTIterator(TreeNode root, boolean reverse){
        this.reverse = reverse;
        pushAll(root);
    }

    public void pushAll(TreeNode root){
        while(root != null){
            st.push(root);
            if(reverse){
                root = root.right;
            }else{
                root = root.left;
            }
        }
    }

    public int next(){
        TreeNode node = st.pop();
        if(reverse){
            pushAll(node.left);
        }else{
            pushAll(node.right);
        }
        return node.val;
    }
    public boolean hasNext(){
        return !st.isEmpty();
    }
}
class Solution {
    public boolean findTarget(TreeNode root, int k) {
        if(root == null) return false;

        BSTIterator left = new BSTIterator(root, false);
        BSTIterator right = new BSTIterator(root, true);

        int ptr1 = left.next();
        int ptr2 = right.next();

        while(ptr1 < ptr2){
            int sum = ptr1 + ptr2;

            if(sum == k){
                return true;
            }else if(sum < k){
                if(left.hasNext()){
                    ptr1 = left.next();
                }else{
                    return false;
                }
            }
            else{
                if(right.hasNext()){
                    ptr2 =right.next();
                }else{
                    return false;
                }
            }
        }
        return false;
    }
}