import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class MaximumDepthOfBT {
    // T.C. - O(N) & S.C. - O(H)
    int maxDepth (TreeNode root) {
        if (root == null) return 0;

        int lh = maxDepth(root.left);
        int rh = maxDepth(root.right);

        return 1 + Math.max(lh, rh);
    }
}