package BinarySearchTrees;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class Search {
    // BRUTEFORCE
    // T.C. - O(H) & S.C. - O(H) -- O(H) = O(LogN)
    TreeNode search (TreeNode root, int val) {
        if (root == null || root.data == val) {
            return root;
        }

        if (val < root.data) {
            return search(root.left, val);
        }

        return search(root.right, val);
    }

    // OPTIMAL
    // T.C. - O(H) & S.C. - O(1) -- O(H) = O(LogN)
    TreeNode searchBST (TreeNode root, int target) {
        if (root == null || root.data == target) {
            return root;
        }

        TreeNode temp = root;

        while (temp != null) {
            if (temp.data == target) {
                return temp;
            }

            if (temp.data > target) {
                temp = temp.left;
            } else {
                temp = temp.right;
            }
        }

        return null;
    }
}
