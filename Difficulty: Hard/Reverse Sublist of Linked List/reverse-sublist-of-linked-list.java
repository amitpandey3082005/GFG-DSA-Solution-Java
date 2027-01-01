/* Structure of a Linked List Node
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
    // function to reverse the list 
    public static void reverse(Node head){
        // Logic to reverse the list 
        Node prev = null;
        Node fr = null;
        Node curr = head;

        while(curr != null){
            fr = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fr;
        }
    }
    Node reverseBetween(int a, int b, Node head) {
       // 1. Breaking the code into 3 list 
       Node dummy = new Node(-1);
       dummy.next = head;
       
       Node temp = dummy;
       for(int i=0;i<a-1;i++){
           temp = temp.next;
       }
       Node tail1 = temp;
       Node head2 = temp.next;
       temp = dummy;
       for(int i=0;i<b;i++){
           temp = temp.next;
       }
       Node tail2 = temp;
       Node head3 = temp.next;
       
       // Breaking the list 
       tail1.next = null;
       tail2.next = null;
       reverse(head2); // reverse the specific sublist
      // connect lists to get linkdlist with reverse sublist order 
       tail1.next = tail2; 
       head2.next = head3;
       
       return dummy.next;
    }
}