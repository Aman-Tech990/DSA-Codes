import java.util.*;

public class DontTryToCount {

    private static boolean check(String x, String s) {
        return x.contains(s);
    }

    private static void solve(String x, String s) {
        int operations = 0;

        while (operations <= 6) {
            if (check(x, s)) {
                System.out.println(operations);
                return;
            }
            x = x + x;
            operations++;
        }

        System.out.println("-1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            String x = sc.next();
            String s = sc.next(); 

            solve(x, s);
        }
    }
}