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
    public Node mergeKLists(Node[] lists) {
        if (lists == null || lists.length == 0) {
           return null;
       }
       int last = lists.length - 1;
       while (last > 0) {
           int i = 0;
           int j = last;

           // merge front and back recursiely 
           while (i < j) {
               lists[i] = mergeTwoLists(lists[i], lists[j]);
               i++;
               j--;
           }
           last = j;
       }
       return lists[0];
    }

    // Do sorted lists ko merge karne ka helper function
    private Node mergeTwoLists(Node temp1, Node temp2) {
        Node dummy = new Node(-1);
        Node temp = dummy;

        while (temp1 != null && temp2 != null) {
            if (temp1.data < temp2.data) {
                temp.next = temp1;
                temp1 = temp1.next;
            } else {
                temp.next = temp2;
                temp2 = temp2.next; 
            }
            temp = temp.next;
        }

        // Attach reamining element 
        if (temp1 != null) {
            temp.next = temp1;
        } else {
            temp.next = temp2;
        }

        return dummy.next;
    }
}
