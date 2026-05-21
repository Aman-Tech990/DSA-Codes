import java.util.*;

public class Buttons {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            long c = sc.nextLong();

            // Code Implementation
            if (c % 2 != 0) {
                if (b > a) {
                    System.out.println("Second");
                } else {
                    System.out.println("First");
                }
            } else {
                if (a > b) {
                    System.out.println("First");
                } else {
                    System.out.println("Second");
                }
            }
        }
    }
}
