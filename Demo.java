import java.util.*;

public class Demo {

    private static boolean isPalindrome(int num) {
        int rev = 0, temp = num;

        while (temp != 0) {
            rev = (rev * 10) + (temp % 10);
            temp /= 10;
        }

        return rev == num;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a num-1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter a num-2: ");
        int num2 = sc.nextInt();

        for (int i = num1; i <= num2; i++) {
            if (isPalindrome(i)) {
                System.out.print(i + " ") ;
            }
        }

    }

}