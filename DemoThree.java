import java.util.LinkedList;

public class DemoThree {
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
        LinkedList<Integer> ll = new LinkedList<>();

        
    }   
}
