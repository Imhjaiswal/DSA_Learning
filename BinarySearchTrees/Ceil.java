package BinarySearchTrees;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class Ceil {
    int findCeil (TreeNode root, int target) {
        int ceil = -1;

        if (root == null) return ceil;

        TreeNode temp = root;

        while (temp != null) {
            if (temp.data >= target) {
                ceil = temp.data;

                if (temp.data == target) {
                    return ceil;
                }

                temp = temp.left;
            } else {
                temp = temp.right;
            }
        }

        return ceil;
    }
}
