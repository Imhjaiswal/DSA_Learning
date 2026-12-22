import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class TopView {
    List<Integer> topView (TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if (root == null) return list;

        Map<Integer, Integer> map = new TreeMap<>();
        
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));

        while (!q.isEmpty()) {
            Pair curr = q.poll();

            TreeNode node = curr.node;
            int hd = curr.hd;

            if (!map.containsKey(hd)) {
                map.put(hd, node.data);
            }

            if (node.left != null) {
                q.offer(new Pair(node.left, hd-1));
            }
            
            if (node.right != null) {
                q.offer(new Pair(node.right, hd+1));
            }
        }

        for (int val: map.values()) {
            list.add(val);
        }

        return list;
    }
}

class Pair {
    TreeNode node;
    int hd;

    Pair (TreeNode node, int hd) {
        this.node = node;
        this.hd = hd;
    }
}