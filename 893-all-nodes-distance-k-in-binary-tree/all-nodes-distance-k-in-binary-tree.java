/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    static class Pair{
        int dis;
        TreeNode node ;
        Pair(int dis, TreeNode node){
            this.dis = dis;
            this.node = node;
        }
    }
    void mapMaker(TreeNode root, HashMap<TreeNode, TreeNode> map, TreeNode parent){
         if(root == null) return ;

         map.put(root, parent);
         mapMaker(root.left, map, root);
         mapMaker(root.right, map, root);
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
      HashMap<TreeNode, TreeNode> map = new HashMap<>();
      List<Integer> list = new ArrayList<>();

      mapMaker(root, map, null);

      Queue<Pair> q = new LinkedList<>();
      HashSet<TreeNode> set = new HashSet<>();
      q.add(new Pair(0, target));
      set.add(target);
      while(!q.isEmpty()){
         Pair p = q.poll();

         int dis = p.dis;
         TreeNode node = p.node;

         if(dis == k){
            list.add(node.val);
         } else{
            TreeNode parent = map.get(node);
            if(parent != null && !set.contains(parent)){ 
                q.add(new Pair(dis+1, parent));
                set.add(parent);
            }
            if(node.left != null && !set.contains(node.left)){
                set.add(node.left);
                q.add(new Pair(dis+1, node.left));
            }
            if(node.right != null && !set.contains(node.right)){
                set.add(node.right);
                q.add(new Pair(dis+1, node.right));
            }
         }

      }   
      return list;
    }
}