import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class MinTimeToBurnBT {
    public int amountOfTime(TreeNode root, int start) {
        if (root == null) return 0;

        Map<TreeNode, TreeNode> parentMap = new HashMap<>();
        TreeNode target = parentPointer(root, parentMap, start);

        Queue<TreeNode> q = new ArrayDeque<>();
        Set<TreeNode> visited = new HashSet<>();

        q.offer(target);
        visited.add(target);

        int time = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            boolean burned = false;

            for (int i=0; i<size; i++) {
                TreeNode curr = q.poll();

                if (curr.left != null && visited.add(curr.left)) {
                    q.offer(curr.left);
                    burned = true;
                }

                if (curr.right != null && visited.add(curr.right)) {
                    q.offer(curr.right);
                    burned = true;
                }

                TreeNode parent = parentMap.get(curr);

                if (parent != null && visited.add(parent)) {
                    q.offer(parent);
                    burned = true;
                }
            }

            if (burned) time++;
        }
        return time;
    }

    TreeNode parentPointer (TreeNode root, Map<TreeNode, TreeNode> parentMap, int start) {
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        TreeNode target = null;

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();

            if (curr.data == start) target = curr;

            if (curr.left != null) {
                parentMap.put(curr.left, curr);
                q.offer(curr.left);
            }
                
            if (curr.right != null) {
                parentMap.put(curr.right, curr);
                q.offer(curr.right);
            }
        }
        return target;
    }
}
