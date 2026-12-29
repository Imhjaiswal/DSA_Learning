package BinarySearchTrees;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class RecoverBST {
    TreeNode first = null;
    TreeNode second = null;
    TreeNode prev = null;

    void recoverTree(TreeNode root) {
        first = null;
        second = null;
        prev = null;

        inorder(root);

        if (first != null && second != null) {
            int temp = first.data;
            first.data = second.data;
            second.data = temp;
        }
    }

    void inorder(TreeNode root) {
        if (root == null) return ;

        inorder(root.left);

        if (prev != null && root.data < prev.data) {
            if (first == null) {
                first = prev;
            }
            second = root;
        }

        prev = root;

        inorder(root.right);
    }
}
