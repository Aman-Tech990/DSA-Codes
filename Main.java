import java.util.*;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class Main {

    // Build Linked List
	static ListNode createList(Scanner sc, int n) {
		ListNode head = null, tail = null;

		for (int i = 0; i < n; i++) {
			ListNode node = new ListNode(sc.nextInt());

			if (head == null) {
				head = tail = node;
			} else {
				tail.next = node;
				tail = tail.next;
			}
		}

		return head;
	}

    static void printList(ListNode head) {

        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }

        System.out.println();
    }

    static int length(ListNode head) {

        int len = 0;

		while (head != null) {
			len++;
			head = head.next;
		}
		
        return len;
    }
	
	static ListNode merge(ListNode head1, ListNode head2)
	{
		ListNode dummy = new ListNode(-1);
		ListNode temp = dummy;

		while (head1 != null && head2 != null) {
			if (head1.val <= head2.val) {
				temp.next = head1;
				head1 = head1.next;
			} else {
				temp.next = head2;
				head2 = head2.next;
			}

			temp = temp.next;
		}

		if (head1 != null) {
			temp.next = head1;
			// temp = temp.next;
			// head1 = head1.next;
		}

		if (head2 != null) {
			temp.next = head2;
			// temp = temp.next;
			// head2 = head2.next;
		}

		return dummy.next;
	}

    public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		ListNode head = createList(sc, n);

		int n2 = sc.nextInt();
		ListNode head2 = createList(sc, n2);

		ListNode ans = merge(head1, head2);

		printList(ans);

    }
}