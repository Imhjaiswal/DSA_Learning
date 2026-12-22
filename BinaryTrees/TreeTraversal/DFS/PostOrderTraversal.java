package TreeTraversal.DFS;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import BinaryTreeImplementation.BTRepresentation.TreeNode;


public class PostOrderTraversal {
    void postOrder (TreeNode node) {
        if (node == null) return ;

        // LEFT
        postOrder(node.left);
        // RIGHT
        postOrder(node.right);
        // PRINT
        System.out.println(node.data);
    }

    // T.C. - O(N) & S.C. - O(2N)
    List<Integer> iterativePostOrder (TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if (root == null) return list;

        Stack<TreeNode> st1 = new Stack<>();
        st1.push(root);

        Stack<TreeNode> st2 = new Stack<>();

        while (!st1.isEmpty()) {
            TreeNode curr = st1.pop();
            st2.push(curr);
            if(curr.left != null) st1.push(curr.left);
            if(curr.right != null) st1.push(curr.right);
        }

        while (!st2.isEmpty()) {
            list.add(st2.pop().data);
        }

        return list;
    }

    // T.C. - O(N) & S.C. - O(N)
    List<Integer> iterativePostOrderOptimal (TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if (root == null) return list;

        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        TreeNode curr = root;

        while (curr != null || !st.isEmpty()) {
            if (curr != null) {
                st.push(curr);
                curr = curr.left;
            }
            else {
                TreeNode temp = st.peek().right;

                if (temp == null) {
                    temp = st.pop();
                    list.add(temp.data);

                    while (!st.isEmpty() && temp == st.peek().right) {
                        temp = st.pop();
                        list.add(temp.data);
                    }
                } else {
                    curr = temp;
                }
            }
        }

        return list;
    }
}
