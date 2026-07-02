import java.util.*;

public class Demo {

    private static int solve(int num) {
        String s = String.valueOf(num);
        int n = s.length();

        char[] arr = s.toCharArray();

        for (int i = 1; i < n; i++) {
            char ch1 = arr[i-1];
            char ch2 = arr[i];
            int val = Math.abs((ch1 - '0') - (ch2 - '0'));
            arr[i-1] = (char)val;
            System.out.print(val + " ");
            
        }
        System.out.println();

        String str = new String(arr);
        return Integer.parseInt(str);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a num: ");
        int n = sc.nextInt();

        while (n != 0) {
            n = solve(n);
            n /= 10;
        }

    }

}