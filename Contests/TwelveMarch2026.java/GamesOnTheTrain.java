import java.util.*;

public class GamesOnTheTrain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            
            int mn = Integer.MAX_VALUE;
            int mx = Integer.MIN_VALUE;

            for (int i = 0; i < n; i++) {
                int h = sc.nextInt();
                mn = Math.min(mn, h);
                mx = Math.max(mx, h);
            }

            System.out.println(mx - mn + 1);
        }   
    }

}
