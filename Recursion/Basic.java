package Recursion;

public class Basic {
    void printName (int N, String name) {
        if (name == null || name.length() == 0) return ;

        if (N <= 0) return ;
        System.out.println(name);
        printName(N-1, name);
    }

    void printNumsFrom1toN (int N) {
        if (N <= 0) return ;

        printNumsFrom1toN(N-1);
        System.out.println(N);
    }

    void printNumsFromNto1 (int N) {
        if (N <= 0) return ;

        System.out.println(N);
        printNumsFromNto1(N-1);
    }

    // PARAMETERIZED RECURSION
    void sumOfFirstN (int N, int sum) {
        if (N < 1) {
            System.out.println(sum);
            return ;
        }

        sum += N;
        sumOfFirstN(N-1, sum);
    }
    
    // FUNCTIONAL RECURSION
    int sumOfFirstNnums (int N, int sum) {
        if (N < 1) {
            return sum;
        }

        sum += N;
        return sumOfFirstNnums(N-1, sum);
    }
}
