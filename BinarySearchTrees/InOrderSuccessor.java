package BinarySearchTrees;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class InOrderSuccessor {
    TreeNode successor (TreeNode root, int val) {
        TreeNode curr = root;
        TreeNode succ = null;

        while (curr != null) {
            if (curr.data > val) {
                succ = curr;
                curr = curr.left;
            } 
            else {
                curr = curr.right;
            }
        }

        return succ;
    }
}