package BinarySearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class NodesAtDistanceK {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> result = new ArrayList<>();

        if (root == null || target == null || k < 0) {
            return result;
        }

        // Store each node's parent.
        Map<TreeNode, TreeNode> parentMap = new HashMap<>();
        parentPointers(root, parentMap);

        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        queue.offer(target);
        visited.add(target);

        int distance = 0;

        // Move outward from target, one distance level at a time.
        while (!queue.isEmpty() && distance < k) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();

                // Visit left child
                if (current.left != null && visited.add(current.left)) {
                    queue.offer(current.left);
                }

                // Visit right child
                if (current.right != null && visited.add(current.right)) {
                    queue.offer(current.right);
                }

                // Visit parent
                TreeNode parent = parentMap.get(current);

                if (parent != null && visited.add(parent)) {
                    queue.offer(parent);
                }
            }
            distance++;
        }

        // The queue contains all nodes at distance k.
        while (!queue.isEmpty()) {
            result.add(queue.poll().data);
        }

        return result;
    }

    void parentPointers(TreeNode root, Map<TreeNode, TreeNode> parentMap) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current.left != null) {
                parentMap.put(current.left, current);
                queue.offer(current.left);
            }

            if (current.right != null) {
                parentMap.put(current.right, current);
                queue.offer(current.right);
            }
        }
    }
}