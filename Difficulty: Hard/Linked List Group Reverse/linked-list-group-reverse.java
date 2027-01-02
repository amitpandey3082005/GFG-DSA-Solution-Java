/* Structure of linked list Node
class Node
{
    int data;
    Node next;
    Node(int key)
    {
        data = key;
        next = null;
    }
}*/

class Solution {
    // Changed return type from void to Node so it returns the new head (prev)
    public static Node reverse(Node head) {
        Node prev = null;
        Node fr = null;
        Node curr = head;

        while (curr != null) {
            fr = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fr;
        }
        return prev;
    }

    public Node reverseKGroup(Node head, int k) {
        if (head == null || k == 1) return head;

        Node dummy = new Node(-1);
        dummy.next = head;
        Node prevTail = dummy;

        while (head != null) {
            Node temp = head;

            // Move temp to the k-th node 
            for (int i = 0; i < k - 1 && temp.next != null; i++) {
                temp = temp.next;
            }

            // Mark start of next group and cut current group
            Node head2 = temp.next;
            temp.next = null;

            // Reverse current group and attach to prevTail
            prevTail.next = reverse(head);

            // Update pointers for next iteration
            prevTail = head;
            head = head2;
        } 
        return dummy.next;
    }
}
