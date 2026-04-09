import java.util.*;

public class DoremyPaint3 {

    private static void solve(int[] arr, int n) {
        int i = 1;
        int k = arr[0] + arr[1];

        if (n == 2) {
            System.out.println("YES");
            return;
        }
        
        while (i < n - 1) {
            int sum = arr[i] + arr[i + 1];
            if (sum != k) {
                System.out.println("NO");
                break;
            }
            i++;
        }
        
        System.out.println("YES");
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            solve(arr, n);
        }

    }
}