import java.util.*;

public class DoremyPaint3 {

    private static void solve(int[] arr, int n) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        List<Integer> freqs = new ArrayList<>(map.values());

        if (freqs.size() >= 3) {
            System.out.println("No");
            return;
        }

        if (freqs.size() == 1) {
            System.out.println("Yes");
            return;
        }

        int freq1 = freqs.get(0);
        int freq2 = freqs.get(1);

        if (freq1 == freq2) {
            System.out.println("Yes");
        } else if (n % 2 != 0 && Math.abs(freq1 - freq2) == 1) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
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