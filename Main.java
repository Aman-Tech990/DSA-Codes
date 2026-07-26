import java.util.*;

class ListNode {
    int val;
    ListNode next;

    public ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class Main {

    private static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

    private static ListNode createList(Scanner sc, int n) {
        ListNode head = null;
        ListNode tail = null;

        for (int i = 0; i < n; i++) {
            ListNode node = new ListNode(sc.nextInt());

            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail = tail.next;
            }
        }

        return head;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ListNode head = createList(sc, n);
        printList(head);

        int k = sc.nextInt();

        if (k >= n) {
            System.out.println("Invalid");
            return;
        }

        // ListNode slow = head;
        // ListNode fast = head;

        // for (int i = 0; i < k; i++) {
        //     fast = fast.next;
        // }

        // while (fast != null && fast.next != null) {
        //     slow = slow.next;
        //     fast = fast.next;
        // }

        // slow.next = slow.next.next;

        ListNode temp = head;
        int i = 0;
        while (i < k) {
            i++;
            temp = temp.next;
        }

        temp.next = temp.next.next;
        
        printList(head);

    }
}