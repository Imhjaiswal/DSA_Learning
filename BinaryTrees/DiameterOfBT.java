import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class DiameterOfBT {
    // BRUTEFORCE
    // T.C. - O(N^2) & S.C. - O(H)
    int maxDiameterBT (TreeNode root) {
        if (root == null) return 0;

        int lh = height(root.left);
        int rh = height(root.right);

        int leftDiameter = maxDiameterBT(root.left);
        int rightDiameter = maxDiameterBT(root.right);

        return Math.max((lh + rh), Math.max(leftDiameter, rightDiameter));
    }

    int height (TreeNode root) {
        if (root == null) return 0;

        int lh = height(root.left);
        int rh = height(root.right);

        return 1 + Math.max(lh , rh);
    }

    // OPTIMAL
    // T.C. - O(N) & S.C. - O(H)
    int diameterBT (TreeNode root) {
        if (root == null) return 0;

        int[]diameter = new int[1];
        findDiameter(root, diameter);
        
        return diameter[0];
    }

    int findDiameter(TreeNode root, int[]diameter) {
        if (root == null) return 0;

        int lh = findDiameter(root.left, diameter);
        int rh = findDiameter(root.right, diameter);

        diameter[0] = Math.max((lh + rh), diameter[0]);

        return 1 + Math.max(lh, rh);
    }
}