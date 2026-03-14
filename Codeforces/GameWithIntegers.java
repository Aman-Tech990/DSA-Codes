import java.util.*;

public class GameWithIntegers {

    private static void solve(int n) {
        if (n % 3 == 0) {
            System.out.println("Second");
        }
        if (n % 3 == 1) {
            System.out.println("First");
        }
        if (n % 3 == 2) {
            System.out.println("First");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            solve(n);
        }

        sc.close();
    }
}