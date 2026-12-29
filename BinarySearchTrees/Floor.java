package BinarySearchTrees;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class Floor {
    int findFloor (TreeNode root, int target) {
        int floor = -1;

        if (root == null) return floor;

        TreeNode temp = root;

        while (temp != null) {
            if (temp.data == target) {
                floor = temp.data;
                return floor;
            }

            if (temp.data > target) {
                temp = temp.left;
            } else {
                floor = temp.data;
                temp = temp.right;
            }
        }

        return floor;
    }
}