package Recursion;

public class FibonacciNum {
    int fibo (int N) {
        if (N == 0) return 0;
        if (N == 1) return 1;
        if (N == 2) return 1;

        return fibo(N-1) + fibo(N-2);
    }
}
