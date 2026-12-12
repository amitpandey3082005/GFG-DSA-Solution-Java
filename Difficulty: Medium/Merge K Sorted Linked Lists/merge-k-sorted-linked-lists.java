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
    public Node mergeKLists(Node[] arr) {
        if (arr == null || arr.length == 0) return null;

        // Pehli list ko initial result maan lo
        Node result = arr[0];

        // Baaki saari lists ko ek-ek karke 'result' mein merge karo
        for (int i = 1; i < arr.length; i++) {
            result = mergeTwoLists(result, arr[i]);
        }

        return result;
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

        // Bache hue nodes ko direct attach kar do
        if (temp1 != null) {
            temp.next = temp1;
        } else {
            temp.next = temp2;
        }

        return dummy.next;
    }
}
