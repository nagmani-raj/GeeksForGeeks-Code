/* Structure of Doubly Linked List Node
class Node
{
    int data;
    Node next;
    Node prev;
    Node(int data)
    {
        this.data = data;
        next = prev = null;
    }
}
*/

class Solution {
    Node insertAtPos(Node head, int p, int x) {
        Node temp = head;
        
        for(int i=0; i<p; i++){
            temp = temp.next;
        }
        
        Node newNode = new Node(x);
        
        newNode.next = temp.next;
        newNode.prev = temp;
        
        if (temp.next != null) {
           temp.next.prev = newNode;
        }
        temp.next = newNode;
        
        return head;
        
    }
}