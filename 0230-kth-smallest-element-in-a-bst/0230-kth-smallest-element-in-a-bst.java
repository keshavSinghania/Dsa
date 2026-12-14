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
    int count = 0;
    int ans = 0;
    public int kthSmallest(TreeNode root, int k) {
        count = 0;
        ans = 0;
        findAns(root, k);
        return ans;
    }
    public void findAns(TreeNode root, int k){
        if(root == null || count >= k) return;
        findAns(root.left, k);
        if(count == k) return;
        count++;
        ans = root.val;
        findAns(root.right, k);
    }
}
