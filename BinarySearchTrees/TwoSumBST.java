package BinarySearchTrees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.TreeMap;

import BinaryTreeImplementation.BTRepresentation.TreeNode;

public class TwoSumBST {
    // BRUTEFORCE
    // T.C. - O(2N) & S.C. - O(2N)
    public boolean twoSum(TreeNode root, int k) {
        if (root == null) return false;

        List<Integer> list = new ArrayList<>();
        morrisInorder(root, list);

        int left = 0;
        int right = list.size()-1;

        while (left < right) {
            long sum = (long) list.get(left) + list.get(right);

            if (sum == k) return true;
            else if (sum < k) left++;
            else right--;
        }
        return false;
    }

    void morrisInorder(TreeNode root, List<Integer> list) {
        TreeNode curr = root;

        while (curr != null) {
            if (curr.left == null) {
                list.add(curr.data);
                curr = curr.right;
            } else {
                TreeNode pred = curr.left;

                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }

                if (pred.right == null) {
                    // Create temporary link
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    // Remove temporary link
                    pred.right = null;

                    list.add(curr.data);
                    curr = curr.right;
                }
            }
        }
    }

    // OPTIMAL
    // T.C. - O(N) & S.C. - O(2H)
    boolean twoSumBST (TreeNode root, int target) {
        if (root == null) return false;

        BSTIterator left = new BSTIterator(root, false);
        BSTIterator right = new BSTIterator(root, false);

        int l = left.next();
        int r = right.next();
        
        while (l < r) {
            int sum = l + r;

            if (sum == target) return true;
            else if (sum < target) l = left.next();
            else r = right.next();
        }
        return false;
    }
}

class BSTIterator {
    private Stack<TreeNode> st = new Stack<>();
    private boolean reverse = true;

    BSTIterator(TreeNode root, boolean reverse) {
        this.reverse = reverse;
        pushAll(root);
    }

    public int next() {
        TreeNode curr = st.pop();
        
        if (reverse == true) pushAll(curr.right);
        else pushAll(curr.left);

        return curr.data;
    }

    public boolean hasNext() {
        return !st.isEmpty();
    }

    private void pushAll(TreeNode root) {
        while (root != null) {
            st.push(root);

            if (reverse == true) root = root.right;
            else root = root.left;
        }
    }
}