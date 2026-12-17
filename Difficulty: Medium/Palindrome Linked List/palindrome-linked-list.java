/*
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    public static Node reverse(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node temp = head.next;
        head.next = null;
        Node newHead = reverse(temp);
        temp.next = head;
        return newHead;
    }

    public boolean isPalindrome(Node head) {
        if (head == null || head.next == null) {
            return true;
        }

        Node slow = head;
        Node fast = head;
        Node temp = head; 
       while (fast.next != null && fast.next.next != null) {
          slow = slow.next;
          fast = fast.next.next;
        }


        Node revHead = reverse(slow.next);
        Node temp1 = head;
        Node temp2 = revHead;

        while (temp2 != null) {
            if (temp1.data != temp2.data) {
                return false;
            }
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return true;
    }
}