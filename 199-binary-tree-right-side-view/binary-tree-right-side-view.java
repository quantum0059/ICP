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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        
        if(root == null) return res;

        Queue<TreeNode> q = new LinkedList<>();
       
        q.offer(root);
        q.offer(null);
        int lastNode = -1;
        while(!q.isEmpty()){
          TreeNode currNode = q.poll();
          if(currNode == null){
            res.add(lastNode);

            if(q.isEmpty()) break;
            else{
                q.offer(null);
            }
          }else{
            lastNode = currNode.val;
          

            if(currNode.left != null){
                q.offer(currNode.left);
            }
            if(currNode.right != null){
                q.offer(currNode.right);
            }
          }
        }

        return res;
    }
}