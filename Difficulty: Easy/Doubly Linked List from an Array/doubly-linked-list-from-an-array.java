/* class Node {
    int data;
    Node next;
    Node prev;

    Node(int d) {
        data = d;
        next = null;
        prev = null;
    }
} */

class Solution {
    public Node createDLL(int arr[]) {
        int n = arr.length;
        
        Node head = new Node(arr[0]);
        Node temp = head;
        
        for(int i=1; i<n; i++){
            Node newn = new Node(arr[i]);
            
            temp.next = newn;
            newn.prev = temp;
            
            temp = newn;
        }
        
        return head;
    }
}