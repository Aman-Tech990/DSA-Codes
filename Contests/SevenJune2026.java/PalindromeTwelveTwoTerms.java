import java.util.*;

public class PalindromeTwelveTwoTerms {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            long n = sc.nextLong();
            
            // Code implementation
            long r = n % 12;
            long a;

            if (r <= 9) {
                a = r;
            } else if (r == 11) {
                a = 11;
            } else { // r == 10
                a = 22;
            }

            if (a > n) {
                System.out.println(-1);
            } else {
                System.out.println(a + " " + (n - a));
            }
            
        }
    }
    
}
