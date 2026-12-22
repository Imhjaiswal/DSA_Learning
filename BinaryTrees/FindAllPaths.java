import java.util.ArrayList;
import java.util.List;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class FindAllPaths {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> list = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        findPaths(root, list, curr);

        return list;
    }

    void findPaths (TreeNode root, List<String> list, List<Integer> curr) {
        if (root == null) return ;

        // TAKE
        curr.add(root.data);

        if (root.left == null && root.right == null) {
            StringBuilder path = new StringBuilder();

            for (int i=0; i<curr.size(); i++) {
                if (i > 0) path.append("->");

                path.append(curr.get(i));
            }
            list.add(path.toString());
        }
        else {
            findPaths(root.left, list, curr);
            findPaths(root.right, list, curr);
        }

        // BACKTRACK
        curr.remove(curr.size()-1);
    }
}