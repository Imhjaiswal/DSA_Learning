import java.util.ArrayList;
import java.util.List;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class RootToNodePath {
    List<Integer> rootToPath (TreeNode root, TreeNode target) {
        List<Integer> list = new ArrayList<>();

        if (root == null) return list;

        findPath(root, target, list);

        return list;
    }

    boolean findPath (TreeNode root, TreeNode target, List<Integer> path) {
        if (root == null) return false;

        path.add(root.data);

        if (root == target) return true;

        if (findPath(root.left, target, path) || findPath(root.right, target, path)) {
            return true;
        }
        // BACKTRACK
        path.remove(path.size()-1);
        
        return false;
    }
}