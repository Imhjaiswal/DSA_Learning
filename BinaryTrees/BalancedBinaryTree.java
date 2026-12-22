import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class BalancedBinaryTree {
    // BRUTEFORCE
    boolean isBalancedBT (TreeNode root) {
        if (root == null) return true;

        int lh = maxDepth(root.left);
        int rh = maxDepth(root.right);

        if (Math.abs(lh - rh) > 1) return false;

        return isBalancedBT(root.left) && isBalancedBT(root.right);
    }

    int maxDepth (TreeNode root) {
        if (root == null) return 0;

        int leftHeight = maxDepth(root.left);
        int rightHeight = maxDepth(root.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    // OPTIMAL
    boolean isBalanced (TreeNode root) {
        return dfsHeight(root) != -1;
    }

    int dfsHeight (TreeNode root) {
        if (root == null) return 0;

        int leftHeight = dfsHeight(root.left);
        if (leftHeight == -1) return -1;

        int rightHeight = dfsHeight(root.right);
        if (rightHeight == -1) return -1;

        if (Math.abs(rightHeight-leftHeight) > 1) return -1;

        return 1 + Math.max(leftHeight, rightHeight);
    }
}