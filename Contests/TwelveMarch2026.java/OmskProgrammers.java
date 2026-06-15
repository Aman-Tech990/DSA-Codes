import java.util.*;

public class OmskProgrammers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int x = sc.nextInt();

            if (a > b) {
                int temp = b;
                b = a;
                a = temp;
            }

            int ans = b - a;
            int div = 1;

            while (a > 0 || b > 0) {
                b /= x;
                if (a > b) {
                    int temp = b;
                    b = a;
                    a = temp;
                }
                ans = Math.min(ans, b - a + div);
                div++;
            }

            System.out.println(ans);
        }
    }
}

