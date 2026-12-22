import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class LeftSideView {
    // T.C. - O(N) & S.C. - O(H)
    List<Integer> leftSView (TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if (root == null) return list;

        leftView(root, 0, list);

        return list;
    }

    void leftView (TreeNode root, int level, List<Integer> list) {
        if (root == null) return ;

        if (level == list.size()) {
            list.add(root.data);
        }

        leftView(root.left, level+1, list);
        leftView(root.right, level+1, list);
    }

    // ITERATIVE APPROACH
    // T.C. - O(N) & S.C. - O(W) --WIDTH
    public List<Integer> leftSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if (root == null) return list;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i=0; i<size; i++) {
                TreeNode curr = q.poll();

                if (i == 0) list.add(curr.data);

                if (curr.left != null) q.offer(curr.left);
                if (curr.right != null) q.offer(curr.right);
            }
        }
        return list;
    }
}