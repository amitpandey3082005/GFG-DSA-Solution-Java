/*  Structure of Linked List Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
} */

class Solution {
    Node sortedMerge(Node head1, Node head2) {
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
}
