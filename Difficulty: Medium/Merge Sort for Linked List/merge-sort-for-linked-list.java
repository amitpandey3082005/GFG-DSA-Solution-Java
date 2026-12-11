/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
} */
class Solution {
    // function to merge list node 
    Node merge(Node head1, Node head2) {
         Node t = new Node(-1); // Dummy node stays at the start
         Node i = head1;
         Node j = head2;
         Node k = t; // Tail pointer builds the merged list

         while (i != null && j != null) {
            if (i.data > j.data) {
                k.next = j;
                j = j.next;
            } else {
                k.next = i;
                i = i.next;
             }
             k = k.next;
         }

        if (i != null) {
            k.next = i; // first list is greter in size than second list 
        } else {
            k.next = j; // second list is greter in size than first list
        }

        return t.next; // Return the head after the dummy node
    }
    // function to merge two sorted list 
    public Node mergeSort(Node head) {
        // Base Case (empty list bhi handle hogi)
        if (head == null || head.next == null) return head;

        Node slow = head;
        Node fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node newHead = slow.next;
        slow.next = null; // break list after slow pointer 

        // Apply mergeSort 
        head = mergeSort(head);
        newHead = mergeSort(newHead);

        return merge(head, newHead);
    }

}