class Solution {
    Node deleteNode(Node head, int key) {
        // Step 1 : Convert into singly linkedlist
        Node temp = head;
        while(temp.next != head){
            temp = temp.next;
        }
        temp.next = null;

        if(head.data == key){
            head = head.next;
            temp.next = head;
            return head;
        }

        // Step 2: traverse just before the key
        Node temp1 = head;
        Node k = head.next;
        while(k != null){
            if(k.data == key){
                temp1.next = k.next;
                if(k == temp){ // when we need to delete last element 
                    temp = temp1;
                }
                break;
            }
            k = k.next;
            temp1 = temp1.next;
        }

        // Now making linked into circular list
        temp.next = head;
        return head;
    }
}
