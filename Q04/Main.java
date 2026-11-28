import java.util.Scanner;

public class Main {
    static void printOdd(int n) {
        if (n < 1) return;
        printOdd(n - 2);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printOdd(n % 2 == 1 ? n : n - 1);
    }
}
