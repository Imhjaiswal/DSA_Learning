import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class LowestCommonAncestor {
    TreeNode lowestCommonAncestor (TreeNode root, TreeNode p, TreeNode q) {
        // BASE CONDITION
        if (root == null || root == p || root == q) {
            return root;
        }

        // VISIT LEFT SIDE
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        // VISIT RIGHT SIDE
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        // RESULT CONDITION
        if (left == null) {
            return right;
        } else if (right == null) {
            return left;
        } else {
            return root;
        }
    }
}