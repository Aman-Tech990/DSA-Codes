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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        ListNode prev = head;
        ListNode temp = head.next;

        int first = -1, last = -1;
        int minDist = Integer.MAX_VALUE;

        int i=2;
        while (temp != null && temp.next != null) {
            if ((temp.val > prev.val &&  temp.val > temp.next.val) || (temp.val < prev.val && temp.val < temp.next.val)) {
                
                if (first == -1) {
                    first = i;
                } else {
                    minDist = Math.min(minDist, i-last);
                }

                last = i;
            }
            prev = temp;
            temp = temp.next;
            i++;
        }

        if (first == -1 || first == last) {
            return new int[]{-1, -1};
        }

        int maxDist = last - first;

        return new int[]{minDist, maxDist};
    }
}