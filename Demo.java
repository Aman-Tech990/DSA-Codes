import java.util.*;

public class Demo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number of population: ");
        int n = sc.nextInt();
        System.out.print("Enter number of years: ");
        int years = sc.nextInt();

        
        for (int i = 1; i <= years; i++) {
            n = (n - (int)(0.2 * n)) + 15;
            if (i % 4 == 0) {
                n -= 9;
            }
        }

        System.out.println("Number of people: " + n);

    }

}