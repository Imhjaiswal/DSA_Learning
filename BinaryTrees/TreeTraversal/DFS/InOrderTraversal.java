package TreeTraversal.DFS;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import BinaryTreeImplementation.BTRepresentation.TreeNode;


public class InOrderTraversal {
    void inOrder (TreeNode node) {
        if (node == null) return ;

        // LEFT
        inOrder(node.left);
        // PRINT
        System.out.println(node.data);
        // RIGHT
        inOrder(node.right);
    }

    List<Integer> iterativeInOrder (TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if (root == null) return list;

        Stack<TreeNode> st = new Stack<>();
        TreeNode curr = root;

        while (true) {
            if (curr != null) {
                st.push(curr);
                curr = curr.left;
            } 
            else {
                if (st.isEmpty()) break;

                curr = st.pop();
                list.add(curr.data);
                curr = curr.right;
            }
        }

        return list;
    }
}
