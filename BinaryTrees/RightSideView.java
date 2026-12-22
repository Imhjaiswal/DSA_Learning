import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class RightSideView {
    // RECURSIVE APPROACH
    // T.C. - O(N) & S.C. - O(H)
    List<Integer> rightSView (TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if (root == null) return list;

        rightView(root, 0, list);

        return list;
    }

    void rightView (TreeNode root, int level, List<Integer> list) {
        if (root == null) return ;

        if (level == list.size()) {
            list.add(root.data);
        }

        rightView(root.right, level+1, list);
        rightView(root.left, level-1, list);
    }

    // ITERATIVE APPROACH
    // T.C. - O(N) & S.C. - O(W) --WIDTH
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if (root == null) return list;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i=0; i<size; i++) {
                TreeNode curr = q.poll();

                if (i == size-1) list.add(curr.data);

                if (curr.left != null) q.offer(curr.left);
                if (curr.right != null) q.offer(curr.right);
            }
        }
        return list;
    }
}