package StackAndQueue.Implementation;

public class QueueImplementation {
    int start = -1;
    int end = -1;
    int currSize = 0;
    int q[] = new int[10];

    void push (int x) {
        if (currSize >= q.length) {
            System.out.println("Queue overflow");
            return ;
        }

        if (currSize == 0) {
            start = 0;
            end = 0;
        } 
        else {
            end = (end + 1) % q.length;
        }

        q[end] = x;
        currSize++;
    }

    int pop () {
        if (currSize == 0) {
            System.out.println("Queue Underflow");
            return -1;
        }

        int el = q[start];

        if (currSize == 1) {
            start = -1;
            end = -1;
        } else {
            start = (start + 1) % q.length;
        }
        currSize--;

        return el;
    }

    int top () {
        if (currSize == 0) {
            System.out.println("Queue underflow");
            return -1;
        }
        return q[start];
    }

    int size () {
        return currSize;
    }
}