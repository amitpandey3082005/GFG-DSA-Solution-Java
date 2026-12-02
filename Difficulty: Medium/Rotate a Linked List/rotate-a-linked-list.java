/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
   }
} */

class Solution {
    // Function to calculate length of linked list
    int calculateLength(Node head) {
        int size = 0;
        Node temp = head;
        while (temp != null) {
            size++;
            temp = temp.next;
        }
        return size;
    }

    public Node rotate(Node head, int k) {
        // Edge cases
        if (head == null || head.next == null) return head;

        int len = calculateLength(head);
        k %= len;

        if (k == 0) return head;

        Node slow = head;
        for (int i = 1; i < k; i++) {
            slow = slow.next;
        }

       
        Node newHead = slow.next;

        // Break the list after the k-th node
        slow.next = null;

        // Traverse to the end of the remaining list to attach the old head
        Node tail = newHead;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = head;

        return newHead;
    }
}
