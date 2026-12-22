import java.util.ArrayList;
import java.util.List;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class PathSum {
    // CHECK IF TREE HASE A PATH WHOSE SUM IS EQUAL TO TARGET
    // L.C. - 112
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;

        targetSum -= root.data;

        if (root.left == null && root.right == null) {
            return targetSum == 0;
        }

        return hasPathSum(root.left, targetSum) || hasPathSum(root.right, targetSum);
    }

    // FIND ALL PATH IN A TREE WHOSE SUM IS EQUAL TO TARGET
    // L.C. - 113
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> list = new ArrayList<>();

        if (root == null) return list;

        findPathSum(root, targetSum, new ArrayList<>(), list);

        return list;
    }

    void findPathSum(TreeNode root, int target, List<Integer> curr, List<List<Integer>> list) {
        if (root == null) return ;

        // TAKE
        curr.add(root.data);
        target -= root.data;

        if (root.left == null && root.right == null) {
            if (target == 0) {
                list.add(new ArrayList<>(curr));
            }
        }
        else {
            findPathSum(root.left, target, curr, list);
            findPathSum(root.right, target, curr, list);
        }

        // BACKTRACK
        curr.remove(curr.size()-1);
    }
}
