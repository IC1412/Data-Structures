/*
Name: Ian Campbell
Class: CS3305/w03
Term: Spring 2024
Instructor: Prof.Wang
Assignment: #3
IDE: Intellij
*/
import java.util.Scanner;

public class TestMyStack {
    public static void main(String[] args){
        MyStack<Integer> stack = new MyStack<>(); //Creates stack for integers
        Scanner scan = new Scanner(System.in); //initializes scanner
        int choice, data;

        //Creates a loop where it continues to operate until user specifies
        do{
            //Display menu
            System.out.println("\n--------MAIN MENU-------");
            System.out.println("1 – Push element");
            System.out.println("2 – Pop element");
            System.out.println("3 – Get top element");
            System.out.println("4 – Get stack size");
            System.out.println("5 – Is empty stack?");
            System.out.println("6 - Print stack");
            System.out.println("7 - Exit program");
            System.out.println();
            System.out.print("Enter option number: ");
            choice = scan.nextInt();
            System.out.println();

            //Methods operated depending on user's choice
            switch (choice){
                //Prompts user to enter integers then provides the stack before and after adding it to the stack
                case 1:
                    System.out.print("Enter value to push: ");
                    data = scan.nextInt();
                    System.out.print("Stack before push: ");
                    stack.printStack();
                    stack.push(data);
                    System.out.print("\nStack after push: ");
                    stack.printStack();
                    break;
                    //Removes top element from the stack and provides results
                case 2:
                    System.out.print("Stack before pop: ");
                    stack.printStack();
                    Integer popped = stack.pop();
                    if(popped != null){
                        System.out.println("Popped element: "+popped);
                    }
                    System.out.print("\nStack after pop: ");
                    stack.printStack();
                    break;
                    //Provides current top element
                case 3:
                    Integer top = stack.Top();
                    if(top != null){
                        System.out.println("Top element: "+top);
                    }
                    break;
                    //Returns Stack size
                case 4:
                    System.out.println("Stack size: "+stack.Size());
                    break;
                    //Checks if the Stack is empty
                case 5:
                    System.out.println("Is stack empty? "+stack.isEmpty());
                    break;
                    //Prints the current stack
                case 6:
                    stack.printStack();
                    break;
                    //Lets user know the program is ending when prompted
                case 7:
                    System.out.println("Exiting program...");
                    break;
                    //Asks user to input options provided in the menu
                default:
                    System.out.println("<Output>");
            }
        }while(choice != 7);
    }
}
