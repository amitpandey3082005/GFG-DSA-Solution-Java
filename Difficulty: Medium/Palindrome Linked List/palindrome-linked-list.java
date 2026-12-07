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
    public boolean isPalindrome(Node head) {
        // creating array lst to store the node values 
        ArrayList<Integer>arr = new ArrayList<>();
        Node temp= head;
        while(temp !=null){
            arr.add(temp.data);
            temp = temp.next; // move temp to next node 
        }
        int i=0,j=arr.size()-1;
        while(i<=j){
            if( ! arr.get(i).equals(arr.get(j)) ) return false;
            i++;j--;
        }
        
        return true;
    }
}