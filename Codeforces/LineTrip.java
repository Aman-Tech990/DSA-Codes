import java.util.*;

public class LineTrip {

    private static void solve(List<Integer> list, int n, int x) {

        int capacity = Integer.MIN_VALUE;

        for (int i = 1; i < n; i++) {
            if (i == n - 1) {
                capacity = Math.max(capacity, 2 * (list.get(i) - list.get(i - 1)));
            } else {
                capacity = Math.max(capacity, list.get(i) - list.get(i - 1));
            }
        }

        System.out.println(capacity);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int x = sc.nextInt();

            List<Integer> list = new ArrayList<>();

            list.add(0);

            for (int i = 0; i < n; i++) {
                list.add(sc.nextInt());
            }

            list.add(x);

            n = n + 2;

            solve(list, n, x);
        }

        sc.close();
    }
}