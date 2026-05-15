import java.util.*;

public class SequenceGame {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int m = sc.nextInt();
            int[] arr = new int[m];
            for (int i = 0; i < m; i++) {
                arr[i] = sc.nextInt();
            }

            // Code Implementation
            List<Integer> res = new ArrayList<>();
            res.add(arr[0]);

            for (int i = 1; i < m; i++) {
                if (arr[i] >= arr[i - 1]) {
                    res.add(arr[i]);
                } else {
                    res.add(arr[i]);
                    res.add(arr[i]);
                }
            }

            System.out.println(res.size());
            for (int num : res) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
