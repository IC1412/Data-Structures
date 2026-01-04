/*
Name: Ian Campbell
Class: CS3305/w03
Term: Spring 2024
Instructor: Prof.Wang
Assignment: #3
IDE: Intellij
*/
import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args){
        MyStack<String> stack = new MyStack<>(); //Creates stack for Strings
        Scanner scan = new Scanner(System.in); //Initializes scanner
        String input = "";
        int choice;

        //Creates a loop where it continues to operate until user specifies
        do{
            //Displays menu
            System.out.println("\n-----------------MAIN MENU---------------");
            System.out.println("1 – Read input string of words");
            System.out.println("2 – Reverse string and display outputs");
            System.out.println("3 – Exit program");
            System.out.println();
            System.out.print("Enter option number: ");
            choice = scan.nextInt();
            scan.nextLine(); //Consumes newline to prevent errors
            System.out.println();
            //Methods operated depending on user's choice
            switch (choice){
                //Prompts user to enter a string then stores it
                case 1:
                    System.out.print("Enter a string: ");
                    input = scan.nextLine(); //String stored
                    System.out.println("String stored");
                    break;
                //Reverse strings and prints it out
                case 2:
                    //Asks user to enter a string if empty
                    if(input.isEmpty()){
                        System.out.println("<Output>");
                    }else{
                        //displays current stack then reverses it
                        System.out.println("Entered string: "+input);
                        Scanner wordscan = new Scanner(input);
                        while(wordscan.hasNext()){
                            stack.push(wordscan.next());
                        }
                        wordscan.close();

                        System.out.print("Reversed String: ");
                        while(!stack.isEmpty()){
                            System.out.print(stack.pop()+ " ");
                        }
                        System.out.println();
                    }
                    break;
                //Lets user know program is ending when they log out
                case 3:
                    System.out.println("Exiting program...");
                    break;
                //Asks user to enter proper options
                default:
                    System.out.println("<Output>");
            }
        }while(choice != 3);
    }
}
