/*
Name: Ian Campbell
Class: CS3305/w03
Term: Spring 2024
Instructor: Prof.Wang
Assignment: #2
IDE: Intellij
*/

/*
This class define a linked list that stores integer values.
*/

public class LinkedList
{
    public Node head, tail;

    //constructor method to create a list of object with head, tail, and size.
    public LinkedList()
    {
        head = null;
        tail = null;
    }

    //method add node to end of list
    public void addLastNode(int data)
    {
        if (tail == null)
            head = tail = new Node(data); //empty list
        else
        {
            tail.next = new Node(data); //link new node as last node
            tail = tail.next; //make tail pointer points to last node
        }
    }

    //======== Your part to complete for this assignment =========

    //method #1: add first node
    public void addFirstNode(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        if(tail == null){
            tail=head;
        }
    }

    //method #2: add node at index
    public void addAtIndex(int index, int data){
        Node current = head;
        int count = 1;
        while(current != null && count < index){
            current = current.next;
            count++;
        }
        if(index == 0)addFirstNode(index);
        else if (current == null)addLastNode(index);
        assert current != null;
        Node temp = current.next;
        current.next = new Node(data);
        (current.next).next = temp;
    }

    //method #3: remove first node
    public void removeFirstNode(){
        head = head.next;
        if(head == null){
            tail = null;
        }
    }
    //method #4: remove last node
    public void removeLastNode(){
        if(head == tail){
            head = tail = null;
        }
        Node temp = head;
        while(temp.next != tail){
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
    }
    //method #5: remove node at index
    public void removeAtIndex(int index){
        if(index == 0) {
            removeFirstNode();
        }
        Node previous = head;
        for(int i = 1; i < index; i++){
            if(previous.next == null){
                return;
            }
            previous = previous.next;
        }
        Node current = previous.next;
        if(current.next == null){
            removeLastNode();
            return;
        }
        previous.next = current.next;
    }

    //method #6: countNodes
    public int countNodes(){
        int count = 0;
        Node temp = head;
        while(temp != null){
            count++;
            temp=temp.next;
        }
        return count;
    }

    //method #7: printInReverse  (Recursive method)
    public void printInReverse(){
        printInReversetask(head);
        System.out.println();
    }

    private void printInReversetask(Node current){
        if(current == null){
            System.out.println("List is Empty");
            return;
        }
        printInReversetask(current.next);
        System.out.print(current.data + " ");
    }

    //================= end of your part ==============

    //method to print out the list
    public void printList()
    {
        Node temp;
        temp = head;
        while (temp != null)
        {
            System.out.print(temp.data + "   ");
            temp = temp.next;
        }
    }

    //class to create nodes as objects
    private class Node
    {
        private int data;  //data field
        private Node next; //link field

        public Node(int item) //constructor method
        {
            data = item;
            next = null;
        }
    }
}
