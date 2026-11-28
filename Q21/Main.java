import java.util.Scanner;

public class Main {
    static String replace(String s, char oldChar, char newChar, int index) {
        if (index == s.length()) return "";
        char current = s.charAt(index);
        if (current == oldChar) current = newChar;
        return current + replace(s, oldChar, newChar, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char oldChar = sc.next().charAt(0);
        char newChar = sc.next().charAt(0);
        System.out.println(replace(s, oldChar, newChar, 0));
    }
}
