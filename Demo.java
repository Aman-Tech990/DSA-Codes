import java.util.*;

public class Demo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stk = new Stack<>();

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        while (n != 0) {
            stk.push(n % 2);
            n /= 2;
        }

        while (!stk.isEmpty()) {
            System.out.print(stk.pop() + " ");
        }

    }
}
