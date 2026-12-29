package BinarySearchTrees;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class InOrderPreDecessor {
    TreeNode predecssor (TreeNode root, int val) {
        TreeNode pred = null;
        TreeNode curr = root;

        while (curr != null) {
            if (curr.data < val) {
                pred = curr;
                curr = curr.right;
            }
            else {
                curr = curr.left;
            }
        }
        return pred;
    }
}