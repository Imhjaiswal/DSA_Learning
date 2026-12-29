package BinarySearchTrees;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class LCAinBST {
    // T.C. - O(H) & S.C. - O(1)
    TreeNode lcaBST (TreeNode root, TreeNode a, TreeNode b) {
        if (root == null || a == null || b == null) return root;

        TreeNode curr = root;

        while (curr != null) {
            if (a.data < curr.data && b.data < curr.data) {
                curr = curr.left;
            }
            else if (a.data > curr.data && b.data > curr.data) {
                curr = curr.right;
            }
            else {
                return curr;
            }
        }
        return null;
    }

    // T.C. - O(H) & S.C. - O(H)
    TreeNode lca (TreeNode root, TreeNode a, TreeNode b) {
        if (root == null || a == null || b == null) return root;

        if (a.data < root.data && b.data < root.data) {
            lca(root.left, a, b);
        } 
        if (a.data > root.data && b.data > root.data) {
            lca(root.right, a, b);
        }
        return root;
    }
}
