import java.util.*;

public class EuclidSeqTwoNum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            Integer[] arr = new Integer[n];
            
            for (int i=0; i<n; i++) {
                arr[i] = sc.nextInt();
            }
            
            // Code implementation
            if (n == 2) {
                System.out.println(Math.max(arr[0], arr[1]) + " " +
                                Math.min(arr[0], arr[1]));
                continue;
            }

            Arrays.sort(arr, (a, b) -> Integer.compare(b, a));

            boolean flag = false;
            for (int i = 0; i < n - 2; i++) {
                if (arr[i] % arr[i + 1] != arr[i + 2]) {
                    flag = true;
                    break;
                }
            }

            if (flag) {
                System.out.println(-1);
                continue;
            }

            System.out.println(Math.max(arr[0], arr[1]) + " " +
                                Math.min(arr[0], arr[1]));
            
        }
    }
    
}
