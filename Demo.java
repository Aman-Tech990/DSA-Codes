import java.util.*;

public class Demo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    while (true) {
            System.out.print("Enter a IP Address: ");
            String s = sc.nextLine();
            int n = s.length();

            int dots = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '.') {
                    dots++;
                }
            }

            if (dots < 4) {
                System.out.println("Invalid Input!");
                continue;
            }

            boolean flag = false;
            String[] str = s.split(".");
            for (int i = 0; i < str.length; i++) {
                int num = 0;
                for (int j = 0; j < str[i].length(); j++) {
                    num = (num * 10) + (str[i].charAt(j) - '0');
                }
                if (num < 0 || num > 255) {
                    System.out.print("Invalid IP!");
                    flag = true;
                    break;
                }
            }

            if (flag) {
                continue;
            } else {
                break;
            }
        }
        
        System.out.println("IP Address is Valid!");
        
        
    }

}