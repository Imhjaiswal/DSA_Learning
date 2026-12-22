package TreeTraversal.DFS;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

import BinaryTreeImplementation.BTRepresentation.TreeNode;


public class PreOrderTraversal {
    // T.C. - O(N) & S.C. - O(N)
    void preOrder (TreeNode node) {
        if (node == null) return ;

        // PRINT ROOT
        System.out.println(node.data);
        // PRINT LEFT
        preOrder(node.left);
        // PRINT RIGHT
        preOrder(node.right);
    }

    // T.C. - O(N) & S.C. - O(N)
    List<Integer> iterativePreOrder (TreeNode root) {
        List<Integer> list = new ArrayList<>();
        
        if (root == null) return list;

        Stack<TreeNode> st = new Stack<>();
        st.add(root);

        while (!st.isEmpty()) {
            TreeNode curr = st.pop();

            list.add(curr.data);

            if (curr.right != null) st.push(curr.right);

            if (curr.left != null) st.push(curr.left);
        }
        return list;
    }
}