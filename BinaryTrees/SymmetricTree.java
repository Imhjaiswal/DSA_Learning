import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class SymmetricTree {
    // T.C. - O(N) & S.C. - O(H)
    boolean isSymmetric (TreeNode root) {
        if (root == null) return true;

        return isMirror(root.left, root.right);
    }

    boolean isMirror(TreeNode left, TreeNode right) {
        if (left == null || right == null) return left == right;

        if (left.data != right.data) return false;

        return isMirror(left.left, right.right) && isMirror(left.right, right.left);
    }
}