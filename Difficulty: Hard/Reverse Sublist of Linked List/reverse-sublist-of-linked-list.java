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
    Node reverseBetween(int a, int b, Node head) {
        // 1. This Approch will have O(n) Space and time Complexcity (But it can be optmized with O(1) space complexcity )
       // crete an ArrayList 
       ArrayList<Node> list = new ArrayList<>();
       // store element 
       Node temp = head;
       while(temp != null){
           list.add(temp);
           temp = temp.next;
       }
       
       int i = a-1,j=b-1;
       while(i<j){
           Node t1 = list.get(i);
           Node t2 = list.get(j);
           list.set(i,t2);
           list.set(j,t1);
           i++;j--;
       }
       
       // Now connecting the Nodes to form the linked list 
       for(i=0;i<list.size();i++){
           list.get(i).next = (i==list.size()-1) ? null : list.get(i+1);
       }
       
       // now return oth index element of the list for linkedlist 
       return list.get(0);
       
    }
}