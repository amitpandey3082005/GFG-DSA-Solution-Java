/* Structure of linked list Node
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
}*/

class Solution {
    // function to return reverse of the list 
    public static Node reverse(Node head){
        // Base case 
        if(head == null || head.next == null) return head;
        // recursive code 
        Node a = head.next;
        head.next = null;
        Node b = reverse(a);
        a.next = head;
        return b;
    }
    public Node inPlace(Node root) {
        Node slow = root;
        Node fast = root;
        
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        
        Node l2 = slow.next;
        slow.next = null;
        Node head2 = reverse(l2);
        
        // Now connecting to the node 
        Node a = root;
        Node b = head2;
        while(a != null && b != null){
            Node nextA = a.next;
            Node nextB = b.next; 
            a.next = b;
            b.next = nextA;
            // Move node pointer
            a = nextA;
            b = nextB;
        }
        
        return root;
    }
}