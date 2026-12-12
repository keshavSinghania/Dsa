class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }

        TreeNode ans = findAns(root, val);

        if (ans.val > val) {
            ans.left = new TreeNode(val);
        } else {
            ans.right = new TreeNode(val);
        }

        return root;
    }

    public TreeNode findAns(TreeNode root, int val) {
        if (root == null) {
            return null;
        }

        if (val < root.val) {
            if (root.left == null) return root;
            return findAns(root.left, val);
        } else {
            if (root.right == null) return root;
            return findAns(root.right, val);
        }
    }
}