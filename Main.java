import java.util.*;

class Student {
    String roll;
    int marks;
    public Student(String roll, int marks) {
        this.roll = roll;
        this.marks = marks;
    }
}

public class Main {
    
    private static int getIndex(String s) {
        int i = 0;
        while (i < s.length() && Character.isLetter(s.charAt(i))) {
            i++;
        }
        
        return i;
    }
    
    public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    int n = sc.nextInt();
		
		Student[] arr = new Student[n];
		
		for (int i=0; i<n; i++) {
		    String roll = sc.next();
		    int marks = sc.nextInt();
		    
		    arr[i] = new Student(roll, marks);
		}
		
		Arrays.sort(arr, (a,b) -> {
		    
		    int idx1 = getIndex(a.roll);
		    int idx2 = getIndex(b.roll);
		    
		    String s1 = a.roll.substring(0, idx1);
		    String s2 = a.roll.substring(0, idx2);
		    
		    int cmp = s1.compareTo(s2);
		    
		    if (cmp != 0) {
		        return cmp;
		    }
		    
		    int num1 = Integer.parseInt(a.roll.substring(idx1));
		    int num2 = Integer.parseInt(b.roll.substring(idx2));
		    
		    return Integer.compare(num1, num2);
		});
		
		for (Student s: arr) {
		    System.out.println(s.roll + " " + s.marks);
		}
		
    }
}