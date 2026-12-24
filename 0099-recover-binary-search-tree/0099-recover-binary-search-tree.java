class Solution {
    TreeNode first = null;
    TreeNode second = null;
    TreeNode prev = null;

    public void recoverTree(TreeNode root) {
        first = null;
        second = null;
        prev = null;

        traverse(root);

        // Swap values, not nodes
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }

    public void traverse(TreeNode root) {
        if (root == null) return;

        traverse(root.left);

        // Business logic
        if (prev != null && prev.val > root.val) {
            if (first == null) {
                first = prev;
            }
            second = root;
        }

        prev = root;

        traverse(root.right);
    }
}