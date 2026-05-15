import java.util.*;

public class UnitedWeStand {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            
            // Code Implementation
            List<Integer> b = new ArrayList<>();
            List<Integer> c = new ArrayList<>();

            int maxi = Integer.MIN_VALUE;
            for (int num : a) {
                maxi = Math.max(maxi, num);
            }

            for (int num : a) {
                if (num != maxi) {
                    b.add(num);
                } else {
                    c.add(num);
                }
            }

            if (b.isEmpty()) {
                System.out.println(-1);
                continue;
            } else {
                System.out.println(b.size() + " " + c.size());
                
                for (int num : b) {
                    System.out.print(num + " ");
                }
                System.out.println();

                for (int num : c) {
                    System.out.print(num + " ");
                }
                System.out.println();
            }
        }
    }
    
}
