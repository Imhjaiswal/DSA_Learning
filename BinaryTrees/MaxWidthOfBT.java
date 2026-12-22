import java.util.LinkedList;
import java.util.Queue;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class MaxWidthOfBT {
    int findMaxWidth (TreeNode root) {
        if (root == null) return 0;

        int maxWidth = 0;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();

            maxWidth = Math.max(maxWidth, size);

            for (int i=0; i<size; i++) {
                TreeNode curr = q.poll();

                if (curr.left != null) {
                    q.offer(curr.left);
                }
                
                if (curr.right != null) {
                    q.offer(curr.right);
                }
            }
        }

        return maxWidth;
    }
}