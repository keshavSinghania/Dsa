/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        Queue<Node> q = new LinkedList<>();
        if(root == null) return root;

        q.add(root);

        while(!q.isEmpty()){
            int size = q.size();

            for(int i = 0; i < size; i++){

                //extract top element
                Node curr = q.poll();

                //point top element next to the q peek if exists
                if(i != size - 1){
                    curr.next = q.peek();
                }
                //if curr left is available store it in q
                if(curr.left != null){
                    q.add(curr.left);
                }
                //if curr right is avialable store it in q as well
                if(curr.right != null){
                    q.add(curr.right);
                }
            }
        }
        return root;
    }
}

// NOTE
// use level order traversal with the help of queque , make sure every next element pointing to the next and last to the null at each level