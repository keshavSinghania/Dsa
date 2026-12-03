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
    public int countNodes(TreeNode root) {
        if (root == null) return 0;
        int height = findHeight(root, 0);

        //finding the maximum and min boundary to get our answer
        int left = (1 << (height - 1)) ;
        int right = (1 << height) - 1;
        int ans = 0;
        //using binary search to find the ans
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (checkValid(mid, root)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    //function to identify the height of the complete binary tree
    public int findHeight(TreeNode root, int height) {
        if (root == null) {
            return height;
        }
        return findHeight(root.left, height + 1);
    }

    //Function to cehck wheather its possible
    public static boolean checkValid(int n, TreeNode curr) {
        int highestBit = Integer.highestOneBit(n);

        for (int mask = highestBit >> 1; mask > 0; mask >>= 1) {
            if ((n & mask) == 0) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
            if(curr == null) return false;
        }
        return true;
    }
}