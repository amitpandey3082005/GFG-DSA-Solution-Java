/*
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
    // Function to reverse the linked list and return the new head
    public static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;
        Node fr = null;
        while (curr != null) {
            fr = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fr;
        }
        return prev;
    }

    public Node addTwoLists(Node head1, Node head2) {
        // Reverse both lists to add from least significant digit
        head1 = reverse(head1);
        head2 = reverse(head2);

        Node dummy = new Node(-1);
        Node t = dummy;
        Node t1 = head1;
        Node t2 = head2;
        int carry = 0;

        while (t1 != null || t2 != null || carry != 0) {
            int sum = carry;

            if (t1 != null) {
                sum += t1.data;
                t1 = t1.next;
            }
            if (t2 != null) {
                sum += t2.data;
                t2 = t2.next;
            }

            if (sum > 9) {
                t.next = new Node(sum % 10);
                carry = 1;
            } else {
                t.next = new Node(sum);
                carry = 0;
            }

            t = t.next;
        }

        // Reverse the result back to forward order
        Node res = reverse(dummy.next);

        // Skip leading zeros if present (e.g., 0 -> 0 -> 5 becomes 5)
        while (res != null && res.data == 0 && res.next != null) {
            res = res.next;
        }

        return res;
    }
}

