import java.util.LinkedList;
import java.util.Queue;

class OrderTraversal {

     // Create binary tree
        //       1
        //      /  \
        //    2     3
        //   / \     \
        //  4   5     6

    // Depth First Traversal (DFS)
    static void preOrderTraversal(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.print(root.val + " ");
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    // Preorder: Root -> Left -> Right  1 -> 2 -> 4 -> 5 -> 3 -> 6

    static void inOrderTraversal(TreeNode root) {
        if (root == null) {
            return;
        }
        inOrderTraversal(root.left);
        System.out.print(root.val + " ");
        inOrderTraversal(root.right);
    }

    // Inorder: Left -> Root -> Right 4 -> 2 -> 5 -> 1 -> 3 -> 6

    static void postOrderTraversal(TreeNode root) {
        if (root == null) {
            return;
        }
        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.print(root.val + " ");
    }

    // Post Order: Left -> Right -> Root  4 -> 5 -> 2 -> 6 -> 3 -> 1

//-----------------------------------------------------------------------------------------------------
    // Breadth First Search (BFS) also known as level order traversal 

    static void BFS(TreeNode root) {
        if (root == null) {
            return;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            TreeNode r = q.poll();
            System.out.println(r.val + " ");
        }
    }

}