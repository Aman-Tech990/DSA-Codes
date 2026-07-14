import java.util.*;

public class DemoTwo {

    private static int[] arr;
    private static int top = -1;
    private static int size;

    private static boolean isEmpty() {
        return top == -1;
    }

    private static boolean isFull() {
        return top == size - 1;
    }

    private static void push(int val) {
        if (isFull()) {
            System.out.println("Stack Overflow!");
            return;
        }
        arr[++top] = val;
    }

    private static int peek() {
        if (isEmpty()) {
            System.out.println("Stack Underflow!");
            return -1;
        }
        return arr[top];
    }

    private static int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow!");
        }
        int val = arr[top--];
        
        return val;
    }

    private static void display() {
        if (isEmpty()) {
            System.out.println("Stack Underflow!");
        }

        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        top = -1;
        arr = new int[size];
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter size of Stack: ");
        size = sc.nextInt();

        arr = new int[size];

        while (true) {
            System.out.println("\nEnter operations you want to perform? ");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Is Empty");
            System.out.println("6. Is Full");
            System.out.println("7. Exit");

            int ch = sc.nextInt();
            
            if (ch <= 0 || ch > 7) {
                System.out.println("Invalid choice! Try again...");
                continue;
            }
            
            if (ch == 1) {
                System.out.print("\nEnter the value you want to push: ");
                int val = sc.nextInt();
                push(val);
            }

            if (ch == 2) {
                System.out.println("\nPopped Element: " + pop());
            }

            if (ch == 3) {
                System.out.println("\nPeek Element: " + peek());
            }
            
            if (ch == 4) {
                display();
            }

            if (ch == 5) {
                System.out.println(isEmpty());
            }

            if (ch == 6) {
                System.out.println(isFull());
            }

            if (ch == 7) {
                System.out.println("Thank you for using!");
                break;
            }
        }

    }
}
