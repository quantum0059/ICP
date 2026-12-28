class Solution {

    void mapMaker(TreeNode root,
                  HashMap<TreeNode, TreeNode> map,
                  TreeNode parent) {

        if (root == null) return;

        map.put(root, parent);

        mapMaker(root.left, map, root);
        mapMaker(root.right, map, root);
    }

    TreeNode findStart(TreeNode root, int start) {
        if (root == null) return null;

        if (root.val == start) return root;

        TreeNode left = findStart(root.left, start);

        if (left != null) return left;

        return findStart(root.right, start);
    }

    public int amountOfTime(TreeNode root, int start) {

        HashMap<TreeNode, TreeNode> map = new HashMap<>();

        mapMaker(root, map, null);

        TreeNode target = findStart(root, start);

        Queue<TreeNode> q = new LinkedList<>();
        HashSet<TreeNode> visited = new HashSet<>();

        q.add(target);
        visited.add(target);

        int time = -1;

        while (!q.isEmpty()) {

            int size = q.size();
            time++;

            for (int i = 0; i < size; i++) {

                TreeNode node = q.poll();

                TreeNode parent = map.get(node);

                if (parent != null && !visited.contains(parent)) {
                    visited.add(parent);
                    q.add(parent);
                }

                if (node.left != null && !visited.contains(node.left)) {
                    visited.add(node.left);
                    q.add(node.left);
                }

                if (node.right != null && !visited.contains(node.right)) {
                    visited.add(node.right);
                    q.add(node.right);
                }
            }
        }

        return time;
    }
}