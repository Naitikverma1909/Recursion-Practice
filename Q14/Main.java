import java.util.Scanner;

public class Main {
    static long fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    static void printSeries(int n, int index) {
        if (index == n) return;
        System.out.print(fib(index) + " ");
        printSeries(n, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printSeries(n, 0);
    }
}
