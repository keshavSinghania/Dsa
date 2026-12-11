/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder str = new StringBuilder();
        if(root == null) return str.toString();

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        str.append(root.val).append(',');

        while(!q.isEmpty()){
            TreeNode top = q.poll();
            if(top.left != null){
                q.add(top.left);
                str.append(top.left.val).append(',');
            }else{
                str.append("#").append(',');
            }
            if(top.right != null){
                q.add(top.right);
                str.append(top.right.val).append(',');
            }else{
                str.append("#").append(',');
            }
        }

        return str.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty()) return null;

        String[] arr = data.split(",");

        TreeNode ans = new TreeNode(Integer.parseInt(arr[0]));
        Queue<TreeNode> q = new LinkedList<>();
        q.add(ans);

        int i = 1;

        while(!q.isEmpty() && i < arr.length){
            TreeNode currNode =  q.poll();

            if(!arr[i].equals("#")){
                currNode.left = new TreeNode(Integer.parseInt(arr[i]));
                q.add(currNode.left);
            }
            i++;

            if(i < arr.length && !arr[i].equals("#")){
                currNode.right = new TreeNode(Integer.parseInt(arr[i]));
                q.add(currNode.right);
            }
            i++;
        }

        return ans;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));