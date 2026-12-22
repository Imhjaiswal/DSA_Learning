import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class ZigZagTraversal {
    List<List<Integer>> zigZagOrSpriralTraversal (TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();

        if (root == null) return list;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        boolean l2R = true;

        while (!q.isEmpty()) {
            List<Integer> level = new ArrayList<>();

            for (int i=0; i<q.size(); i++) {
                TreeNode node = q.poll();

                level.add(node.data);

                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }

            if (!l2R) Collections.reverse(level);

            list.add(level);
            l2R = !l2R;
        }
        return list;
    }
}