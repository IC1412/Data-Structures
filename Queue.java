/*
Name: Ian Campbell
Class: CS3305/w03
Term: Spring 2024
Instructor: Prof.Wang
Assignment: #4
IDE: Intellij
*/

public class Queue<E> {
    private Node<E> head, tail;
    private int size;

    //Nested Node Class
    private static class Node<E> {
        private final E data;
        private Node<E> next;

        public Node(E data) {
            this.data = data;
            this.next = null;
        }
    }

    // Constructor to initialize empty queue
    public Queue(){
        head = tail = null;
        size = 0;
    }

    //Prints out Queue
    public void printQueue(){
        Node<E> current = head;
        while (current != null) {
            System.out.print(current.data + "  ");
            current = current.next;
        }
        System.out.println();
    }

    //Adds an element to the end of the queue
    public void enqueue(E e){
        Node<E> newNode = new Node<>(e);
        if(isEmpty()){
            head = tail = newNode;
        } else {
            tail.next = newNode; //Sets the Node at the end
            tail = newNode;      //sets the Node as the new final element
        }
        size++;                  //Increases queue size
    }

    //Removes and returns the front element
    public E dequeue(){
        if(head == null){
            System.out.println("Queue is empty. No front element"); //Informs user that the queue is empty
            return null;
        }
        E removed = head.data;
        head = head.next;
        size--;
        if (head == null){
            tail = null;
        }
        return removed;
    }

    //Adds the front element
    public E front(){
        if (isEmpty()){
            System.out.println("Queue is empty. No front element");
            return null;
        }
        return head.data;
    }

    //Return the current size of the queue
    public int Size(){

        return size;
    }

    //Provides condition for empty queue
    public boolean isEmpty(){
        return size == 0;
    }
}
