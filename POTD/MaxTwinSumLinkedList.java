/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {

    private ListNode reverse(ListNode node) {
        ListNode prev = null;
        ListNode curr = node;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    public int pairSum(ListNode head) {
    // ++++++++ O(1) Space Solution +++++++++++
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        } 

        ListNode temp1 = head;
        ListNode temp2 = reverse(slow);

        int maxSum = 0;
        while (temp1 != null && temp2 != null) {
            int sum = temp1.val + temp2.val;
            maxSum = Math.max(maxSum, sum);
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return maxSum;


    // O(N) Speace Solution
        // List<Integer> list = new ArrayList<>();
        // ListNode temp = head;

        // while (temp != null) {
        //     list.add(temp.val);
        //     temp = temp.next;
        // }

        // int maxSum = Integer.MIN_VALUE, n = list.size();
        // for (int i=0; i<n/2; i++) {
        //     int sum = list.get(i) + list.get(n-i-1);
        //     maxSum = Math.max(maxSum, sum);
        // }

        // return maxSum;
    }
}