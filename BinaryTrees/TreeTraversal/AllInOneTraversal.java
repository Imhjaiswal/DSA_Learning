package TreeTraversal;

import java.util.List;
import java.util.Stack;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class AllInOneTraversal {
    // T.C. - O(3N) & S.C. - O(4N)
    void treeTraversal (TreeNode root, List<Integer> pre, List<Integer> in, List<Integer> post) {
        if (root == null) return ;
        Stack<Pair> st = new Stack<>();
        st.push(new Pair(root, 1));

        while (!st.isEmpty()) {
            Pair it = st.pop();

            // PRE-ORDER
            if (it.count == 1) {
                pre.add(it.node.data);
                it.count++;
                st.push(it);

                if (it.node.left != null) {
                    st.push(new Pair(it.node.left, 1));
                }
            }
            // IN-ORDER
            else if (it.count == 2) {
                in.add(it.node.data);
                it.count++;
                st.push(it);

                if (it.node.right != null) {
                    st.push(new Pair(it.node.right, 1));
                }
            }
            // POST-ORDER
            else {
                post.add(it.node.data);
            }
        }
    }
}

class Pair {
    TreeNode node;
    int count;

    Pair (TreeNode node, int count) {
        this.node = node;
        this.count = count;
    }
}