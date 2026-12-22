import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class IdenticalTrees {
    // T.C. - O(N) & S.C. - O(H)
    boolean isIdentical (TreeNode m, TreeNode n) {
        if (m == null || n == null) {
            return m == n;
        }

        return (m.data == n.data) && isIdentical(m.left, n.left) && isIdentical(m.right, n.right);
    }
}