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
    private int idx;
    public String serialize(TreeNode root) {
       
       StringBuilder sb = new StringBuilder();
       preOrder(root, sb);
       sb.setLength(sb.length()-1);

       return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] tokens = data.split(",");
        idx = 0;
        return build(tokens);
    }

    TreeNode build(String[] tokens){
        String token = tokens[idx++];

        if(token.equals("#")){
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = build(tokens);
        node.right = build(tokens);

        return node; 
    }

    void preOrder(TreeNode root, StringBuilder sb){
       if (root == null) {
            sb.append("#,");
            return;
       }

        sb.append(root.val).append(',');
        preOrder(root.left, sb);
        preOrder(root.right, sb);
        return;
   }
}
// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));