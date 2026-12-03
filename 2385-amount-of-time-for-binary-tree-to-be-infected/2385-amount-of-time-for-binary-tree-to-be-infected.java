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
    public int amountOfTime(TreeNode root, int start) {
        //find starting point node
        TreeNode starting = startNode(root, start);

        //store parents node that is prev nodes
        Map<TreeNode,TreeNode> parentsMap = new HashMap<>();
        storeParents(root, parentsMap);
        
        //to avoid visiting the node which i had already visited
        Set<TreeNode> visited = new HashSet<>();
        int[] ans = {0};
        findInfectionTime(starting, 0, visited, ans, parentsMap);
        return ans[0];
    }

    //function to find the start node (from where the infection to start)
    public TreeNode startNode(TreeNode root , int start){
        if(root == null){
            return null;
        }
        if(root.val == start){
            return root;
        }
        TreeNode left = startNode(root.left , start);
        if(left != null){
            return left;
        }
        return startNode(root.right, start);
    }

    //function to store the parent node of all the nodes
    public void storeParents(TreeNode root, Map<TreeNode,TreeNode> parentsMap){
        if(root == null){
            return;
        }
        if(root.left != null){
            parentsMap.put(root.left, root);
            storeParents(root.left, parentsMap);
        }
        if(root.right != null){
            parentsMap.put(root.right, root);
            storeParents(root.right, parentsMap);
        }
        return;
    }

    //function to traverse at all the direction and increment ans according to that
    public void findInfectionTime(TreeNode currNode, int currLength, Set<TreeNode> visited, int[] ans,Map<TreeNode, TreeNode> parentsMap ){
        if(currNode == null){
            return;
        }
        //mark current node visited and update answer
        visited.add(currNode);
        ans[0] = Math.max(currLength, ans[0]);

        //traverse left , if possible
        if(currNode.left != null && !visited.contains(currNode.left)){
            findInfectionTime(currNode.left, currLength + 1, visited, ans, parentsMap);
        }
        //traverse right , if possible
        if(currNode.right != null && !visited.contains(currNode.right)){
            findInfectionTime(currNode.right, currLength + 1, visited, ans, parentsMap);
        }
        //traverse to the direction of parents that is prev
        if(parentsMap.containsKey(currNode)){
            TreeNode currParent = parentsMap.get(currNode);
            if(!visited.contains(currParent)){
                findInfectionTime(currParent, currLength + 1, visited, ans, parentsMap);
            }
        }
    }
}