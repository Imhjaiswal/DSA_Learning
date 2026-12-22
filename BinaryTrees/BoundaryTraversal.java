import java.util.ArrayList;
import java.util.List;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class BoundaryTraversal {
    // T.C. - O(N) & S.C. - O(H)
    List<Integer> boundaryTraversal (TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if (root == null) return list;

        if (!isLeafNode(root)) {
            list.add(root.data);
        }
        leftBoundary(root, list);
        addLeafNodes(root, list);
        rightBoundary(root, list);
        
        return list;
    }

    boolean isLeafNode (TreeNode root) {
        return root.left == null && root.right == null;
    }

    void leftBoundary (TreeNode root, List<Integer> list) {
        TreeNode node = root.left;

        while (node != null) {
            if (!isLeafNode(node)) {
                list.add(node.data);
            }

            if (node.left != null) node = node.left;
            else node = node.right;
        }
    }

    void addLeafNodes (TreeNode root, List<Integer> list) {
        if (root == null) return ;

        if (root.left == null && root.right == null) {
            list.add(root.data);
            return ;
        }

        addLeafNodes(root.left, list);
        addLeafNodes(root.right, list);
    }

    void rightBoundary (TreeNode root, List<Integer> list) {
        TreeNode curr = root.right;

        List<Integer> temp = new ArrayList<>();

        while (curr != null) {
            if (!isLeafNode(curr)) {
                temp.add(curr.data);
            }

            if (curr.right != null) {
                curr = curr.right;
            } else {
                curr = curr.left;
            }
        }

        for (int i=temp.size()-1; i>=0; i--) {
            list.add(temp.get(i));
        }
    }
}
