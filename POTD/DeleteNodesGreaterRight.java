/* Structure of linked list node
class Node {

    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/
class Solution {
    
    Node reverse(Node head) {
        Node prev = null;
        Node curr = head;
        
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        
        return prev;
    }
    
    Node compute(Node head) {
        // Optimal --> O(n) T.C. & O(1) S.C.
        head = reverse(head);
        
        int maxSeen = head.data;
        
        Node curr = head;
        
        while (curr != null && curr.next != null) {
            
            if (curr.next.data < maxSeen) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
                maxSeen = curr.data;
            }
        }
        
        return reverse(head);
        
        
        // //  Brute force --> O(n^2)
        // Node dummy = new Node(0);
        // dummy.next = head;
        
        // Node prev = dummy;
        // Node curr = head;
        
        // while (curr != null) {
            
        //     boolean delete = false;
        //     Node temp = curr;
            
        //     while (temp != null) {
        //         if (temp.data > curr.data) {
        //             delete = true;
        //             break;
        //         }
        //         temp = temp.next;
        //     }
            
        //     if (delete) {
        //         prev.next = curr.next;
        //         curr = curr.next;
        //     } else {
        //         prev = curr;
        //         curr = curr.next;
        //     }
        // }
        
        // return dummy.next;
    }
}