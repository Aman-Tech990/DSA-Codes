import java.util.*;

public class CoverWater {

    private static void solve(String s, int n) {
        boolean threeEmptyCells = false;
        int totalEmptyCells = 0;
        
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '.' && i + 1 < n && s.charAt(i + 1) == '.' && i + 2 < n && s.charAt(i + 2) == '.') {
                threeEmptyCells = true;
                break;
            }

            if (s.charAt(i) == '.') {
                totalEmptyCells++;
            }
        }

        if (threeEmptyCells) {
            System.out.println(2);
        } else {
            System.out.println(totalEmptyCells);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            solve(s, n);
        }

        sc.close();
    }
}
