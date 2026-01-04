/*
Name: Ian Campbell
Class: CS3305/w03
Term: Spring 2024
Instructor: Prof.Wang
Assignment: #4
IDE: Intellij
*/

import java.util.Scanner;
public class TestQueue {
    public static void main(String[] args){
        Queue<Integer> queue = new Queue<>(); //Creates Queue for integers
        Scanner scan = new Scanner(System.in); //initializes scanner
        int choice, value;

        //Creates a loop where it continues to operate until user specifies
        do{
            //Display menu
            System.out.println("\n--------MAIN MENU-------");
            System.out.println("1 – Enqueue element");
            System.out.println("2 – Dequeue element");
            System.out.println("3 – Get front element");
            System.out.println("4 – get queue size");
            System.out.println("5 – Is Empty queue?");
            System.out.println("6 - Print queue");
            System.out.println("7 - Exit program");
            System.out.println();
            System.out.print("Enter option number: ");
            choice = scan.nextInt();
            System.out.println();

            //Methods operated depending on user's choice
            switch (choice){
                //Prompts user to enter integer then shows the Queue before and after enqueue
                case 1:
                    System.out.print("Enter value to enqueue: ");
                    value = scan.nextInt();
                    System.out.print("Queue before enqueue: ");
                    queue.printQueue();
                    queue.enqueue(value);
                    System.out.print("Queue after enqueue:  ");
                    queue.printQueue();
                    break;
                //Removes and prints out the front element and the Queue before and after dequeue
                case 2:
                    System.out.print("Queue before dequeue: ");
                    queue.printQueue();
                    Integer dequeued = queue.dequeue();
                    if(dequeued != null){
                        System.out.print("Dequeued element: "+dequeued);
                    }
                    System.out.print("\nQueue after dequeue:  ");
                    queue.printQueue();
                    break;
                //Prints out the Queue before printing out the front element
                case 3:
                    System.out.print("Queue before retrieving front: ");
                    queue.printQueue();
                    Integer front = queue.front();
                    if(front != null){
                        System.out.print("Front element: "+front);
                    }
                    break;
                //Prints out the Queue and its current size
                case 4:
                    System.out.print("Queue before checking size: ");
                    queue.printQueue();
                    System.out.print("Queue size: "+queue.Size());
                    break;
                //Prints out the Queue then checks whether it's empty or not
                case 5:
                    System.out.print("Queue before checking empty status: ");
                    queue.printQueue();
                    System.out.println("Is queue empty? "+queue.isEmpty());
                    break;
                //Prints out the current Queue content
                case 6:
                    System.out.print("Queue content: ");
                    queue.printQueue();
                    break;
                //Ends the program
                case 7:
                    System.out.println("Exiting program...");
                //Prompts the user reenter a number from the menu
                default:
                    System.out.print("Invalid option. Please try again");
            }

        }while(choice != 7);
    }
}
