import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class MaximumPathSum {
    // BRUTEFORCE
    int maxPathSumBT(TreeNode root) {
        if (root == null) return Integer.MIN_VALUE;

        int left = Math.max(0,maxGain(root.left));
        int right = Math.max(0,maxGain(root.right));

        int currSum = root.data + left + right;

        int leftSum = maxPathSumBT(root.left);
        int rightSum = maxPathSumBT(root.right);

        return Math.max(currSum, Math.max(leftSum, rightSum));
    }

    int maxGain(TreeNode root) {
        if (root == null) return 0;

        int left = Math.max(0, maxGain(root.left));
        int right = Math.max(0, maxGain(root.right));

        return root.data + Math.max(left, right);
    }

    // OPTIMAL
    int maxPathSum (TreeNode root) {
        int[]maxi = new int[1];
        maxi[0] = Integer.MIN_VALUE;

        maxPath(root, maxi);

        return maxi[0];
    }

    int maxPath (TreeNode root, int maxi[]) {
        if (root == null) return 0;

        int left = maxPath(root.left, maxi);
        int right = maxPath(root.right, maxi);

        maxi[0] = Math.max(maxi[0], root.data + left + right);

        return root.data + Math.max(left, right);
    }
}
