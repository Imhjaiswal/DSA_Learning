package BinarySearchTrees;

import java.util.Arrays;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class BSTfromPreOrderTraversal {
    TreeNode treeFromPreOrder (int preOrder[]) {
        int inOrder[] = preOrder;
        Arrays.sort(inOrder);

        TreeNode root = new TreeNode(preOrder[0]);
        
        return root;
    }
}