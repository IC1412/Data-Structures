/*
Name: Ian Campbell
Class: CS3305/w03
Term: Spring 2024
Instructor: Prof.Wang
Assignment: #3
IDE: Intellij
*/

public class MyStack<E> {
    private Node<E> top;    // Points to the top element
    private int size;       // Tracks the number of elements in a stack

    //Nested Node Class
    private static class Node<E>{
        private final E data;   //
        private Node<E> next;   //

        public Node(E data){
            this.data = data;
            this.next = null;
        }
    }

    //Initializes an empty stack
    public MyStack(){
        top = null;
        size = 0;
    }

    //Provides condition for empty stacks
    public boolean isEmpty(){
        return size == 0;
    }

    //Pushes element onto stack
    public void push(E e){
        Node<E> newNode = new Node<>(e);
        newNode.next = top; //Focuses on the previous top
        top = newNode;      //Updates top element
        size++;             //Increases number of element
    }

    //Erases top element from stack
    public E pop(){
        if(isEmpty()){
            System.out.println("<Output>"); //Lets user know if stack is empty
            return null;
        }
        E PoppedValue = top.data; //Brings top data
        top = top.next;           //Removes top node
        size--;                   //Decreases element size
        return PoppedValue;
    }

    //Gets top element
    public E Top(){
        if(isEmpty()){
            System.out.println("<Output>");
            return null;
        }
        return top.data;
    }

    //Returns current stack size
    public int Size(){
        return size;
    }

    //Prints stack elements in order
    public void printStack(){
        if(isEmpty()){
            System.out.println("<Output>");
            return;
        }
        Node<E> current = top;
        while(current != null){
            System.out.print(current.data + " "); //Prints stack elements until it reaches a null element
            current = current.next;
        }
        System.out.println();
    }

}
