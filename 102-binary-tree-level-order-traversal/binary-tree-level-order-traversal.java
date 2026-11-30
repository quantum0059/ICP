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
    public List<List<Integer>> levelOrder(TreeNode root) {
            List<List<Integer>> list = new ArrayList<>();
            if(root == null) return list;

            List<Integer> l = new ArrayList<>();
            Queue<TreeNode> q = new LinkedList<>();

            q.add(root);
            q.add(null);

            while(!q.isEmpty()){
                TreeNode currNode = q.poll();
                if(currNode == null){
                    list.add(new ArrayList<>(l));
                    l.clear();
                    if(q.isEmpty()){
                        break;
                    }else{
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
            return list;
    }
}