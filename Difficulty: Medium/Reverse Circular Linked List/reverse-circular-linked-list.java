/* Linked List Node Structure
class Node { 
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/
class Solution {
    // function to reverse a linkedlist 
    public static void reverse(Node head){
        Node prev = null;
        Node curr = head;
        Node fr = null;
        
        while(curr != null){
            fr = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fr;
        }
    }
    public Node reverseCircular(Node head) {
        // Step 1 : Convert it into asingly linkedlist 
        Node tail = head;
        while(tail.next != head){
            tail= tail.next;
        }
        tail.next = null;
        reverse(head);
        head.next = tail;
        
        return tail;
    }
}