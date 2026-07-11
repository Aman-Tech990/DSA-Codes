import java.util.*;

public class Demo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        int n = sc.nextInt();

        String[] arr = s1.split("-");
        String date = arr[0], month = arr[1], year = arr[2];
        int intDate = 0, intMonth = 0, intYear = 0;
        for (int i = 0; i < date.length(); i++) {
            intDate = (intDate * 10) + (date.charAt(i) - '0');
        }
        for (int i = 0; i < month.length(); i++) {
            intMonth = (intMonth * 10) + (month.charAt(i) - '0');
        }
        for (int i = 0; i < year.length(); i++) {
            intYear = (intYear * 10) + (year.charAt(i) - '0');
        }
    
        
        intDate += n;
        
        if (intMonth == 1 || intMonth == 3 || intMonth == 5 || intMonth == 7 || intMonth == 8 || intMonth == 10
                || intMonth == 12) {
            intMonth += intDate / 31;
            intDate %= 31;
            if (intMonth > 12) {
                intYear += (intMonth / 12);
                intMonth %= 12;
            }
        } else if (intMonth == 2) {
            if (intYear % 4 != 0) {
                month += (intDate / 28);
                intDate %= 28;
                if (intMonth > 12) {
                    year += intMonth / 12;
                    intMonth %= 12;
                }
            } else {
                month += (intDate / 29);
                intDate %= 29;
                if (intMonth > 12) {
                    year += intMonth / 12;
                    intMonth %= 12;
                }
            }
        } else {
            intMonth += intDate / 30;
            intDate %= 30;

            if (intMonth > 12) {
                intYear += (intMonth / 12);
                intMonth %= 12;
            }
        }

        System.out.println(intDate + "-" + intMonth + "-" + intYear);
        
    }
} 