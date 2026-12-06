package StackAndQueue.Implementation;

public class StackImplementation {
    int top = -1;
    int st[] = new int[10];

    void push(int x) {
        if (top >= st.length-1) {
            System.out.print("Stack Overflow"); 
            return ;
        }
        top++;
        st[top] = x;
    }

    int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return st[top--];
    }

    int top() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return st[top];
    }

    int size() {
        return top + 1;
    }
}