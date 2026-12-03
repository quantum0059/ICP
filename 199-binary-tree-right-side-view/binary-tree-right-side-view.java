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
        if(root == null) return new ArrayList<>();
        List<List<Integer>> list = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        List<Integer> l = new ArrayList<>();

        q.offer(root);
        q.offer(null);
        while(!q.isEmpty()){
          TreeNode currNode = q.poll();
          if(currNode == null){
            list.add(new ArrayList<>(l));
            l = new ArrayList<>();

            if(q.isEmpty()) break;
            else{
                q.offer(null);
            }
          }else{
            l.add(currNode.val);
          

            if(currNode.left != null){
                q.offer(currNode.left);
            }
            if(currNode.right != null){
                q.offer(currNode.right);
            }
          }
        }

        List<Integer> res = new ArrayList<>();

        for(List<Integer> a: list){
            res.add(a.get(a.size()-1));
        }

        return res;
    }
}