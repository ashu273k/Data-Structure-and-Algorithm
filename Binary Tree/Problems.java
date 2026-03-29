public class Problems {
    
    public static boolean isMirror(TreeNode node1, TreeNode node2) {
        if (node1 == null && node2 == null) {
            return true;
        } else if (node1 == null || node2 == null) {
            return false;
        } else if (node1.val != node2.val) {
            return false;
        }

        return isMirror(node1.left, node2.right) && isMirror(node1.right, node2.left);
    }

    public static void main(String[] args) {
        // Tree 1
        TreeNode a = new TreeNode(1);
        a.left = new TreeNode(2);
        a.right = new TreeNode(3);

        // Tree 2 (mirror of Tree 1)
        TreeNode b = new TreeNode(1);
        b.left = new TreeNode(3);
        b.right = new TreeNode(2);

        boolean result = isMirror(a, b);
        System.out.println("Are the trees mirror images? " + result); // Should print true

        // Not mirror example
        TreeNode c = new TreeNode(1);
        c.left = new TreeNode(2);

        TreeNode d = new TreeNode(1);
        d.right = new TreeNode(2);

        System.out.println("Are the trees mirror images? " + isMirror(c, d)); // Should print true

        // Not mirror example (different structure)
        TreeNode e = new TreeNode(1);
        e.left = new TreeNode(2);

        TreeNode f = new TreeNode(1);
        f.left = new TreeNode(2);

        System.out.println("Are the trees mirror images? " + isMirror(e, f)); // Should print false
    }
}
