/*
Name: Ian Campbell
Class: CS3305/w03
Term: Spring 2024
Instructor: Prof.Wang
Assignment: #2
IDE: Intellij
*/
import java.util.Scanner;


public class myTest
{
    public static void main (String[] args)
    {
        LinkedList List = new LinkedList(); //create a list object
        Scanner scan = new Scanner(System.in);
        int option, index, data;
        do {
            System.out.println("\n---------MAIN MENU--------");
            System.out.println("1 – Add First Node");
            System.out.println("2 – Add Last Node");
            System.out.println("3 – Add At Index");
            System.out.println("4 – Remove First Node");
            System.out.println("5 – Remove Last Node");
            System.out.println("6 – Remove At Index");
            System.out.println("7 – Print List Size");
            System.out.println("8 – Print List (Forward)");
            System.out.println("9 – Print List (In Reverse)");
            System.out.println("10- Exit program");
            System.out.println("Enter option number:");
            option = scan.nextInt();

            switch (option){
                case 1:
                    System.out.print("Enter value to add: ");
                    data = scan.nextInt();
                    System.out.println("Adding value "+data+" as first node.");
                    System.out.print("List content before adding "+data+" is: ");
                    List.printList();
                    List.addFirstNode(data);
                    System.out.print("\nList content after adding "+data+" is: ");
                    List.printList();
                    break;
                case 2:
                    System.out.print("Enter value to add: ");
                    data = scan.nextInt();
                    System.out.println("Adding value "+data+" as last node");
                    System.out.print("List content before adding "+data+" is: ");
                    List.printList();
                    List.addLastNode(data);
                    System.out.print("\nList of content after adding "+data+" is: ");
                    List.printList();
                    break;
                case 3:
                    System.out.print("Enter index to insert at: ");
                    index = scan.nextInt();
                    if(index < 0 || index > List.countNodes()){
                        System.out.println("Invalid index, try again.");
                    }else{
                        System.out.print("Enter value to insert: ");
                        data = scan.nextInt();
                        System.out.println("Adding value "+data+" at index "+index);
                        System.out.print("List content before adding at index: ");
                        List.printList();
                        List.addAtIndex(index, data);
                        System.out.print("\nList of content after adding at index: ");
                        List.printList();
                    }
                    break;
                case 4:
                    if(List.head == null){
                        System.out.println("List is Empty");
                    }else{
                        System.out.print("List of content before removing first node: ");
                        List.printList();
                        List.removeFirstNode();
                        System.out.print("\nList of content after removing first node: ");
                        List.printList();
                    }
                    break;
                case 5:
                    if(List.head == null){
                        System.out.println("List is Empty");
                    }else{
                        System.out.print("List of content before removing last node: ");
                        List.printList();
                        List.removeLastNode();
                        System.out.print("\nList of content after removing last node: ");
                        List.printList();
                    }
                    break;
                case 6:
                    if(List.head == null){
                        System.out.println("List is Empty");
                    }else{
                        System.out.print("Enter Index to remove node at: ");
                        index = scan.nextInt();
                        if(index < 0 || index >= List.countNodes()){
                            System.out.println("Invalid index, try again.");
                        }else{
                            System.out.print("List of content before removing node at index: ");
                            List.printList();
                            List.removeAtIndex(index);
                            System.out.print("\nList of content after removing node at index: ");
                            List.printList();
                        }
                    }
                    break;
                case 7:
                    System.out.print("Current list size: "+List.countNodes());
                    break;
                case 8:
                    if(List.head == null) {
                        System.out.println("List is Empty");
                    }else{
                        System.out.print("List forward is: ");
                        List.printList();
                    }
                    break;
                case 9:
                    if(List.head == null){
                        System.out.println("List is Empty");
                    }else {
                        System.out.print("List in Reverse is: ");
                        List.printInReverse();
                    }
                    break;
                case 10:
                    System.out.println("Exiting Program...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }while(option != 10);

    }
}