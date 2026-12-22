package TreeTraversal.BFS;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import BinaryTreeImplementation.BTRepresentation.TreeNode;


// T.C. - O(N) & S.C. - O(N)
public class LevelOrderTraversal {
    void bfs (TreeNode root) {
        if (root == null) return ;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();

            System.out.println(curr.data + " ");

            if (curr.left != null) q.add(curr.left);

            if (curr.right != null) q.add(curr.right);
        }
    }

    List<Integer> bfsTraversal (TreeNode root) {
        List<Integer> result = new ArrayList<>();

        if (root == null) return result;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();

            result.add(curr.data);

            if (curr.left != null) q.add(curr.left);

            if (curr.right != null) q.add(curr.right);
        }

        return result;
    }
}