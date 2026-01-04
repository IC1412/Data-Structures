/*
Name: Ian Campbell
Class: CS3305/w03
Term: Spring 2024
Instructor: Prof.Wang
Assignment: #3
IDE: Intellij
*/
import java.util.Scanner;

public class CheckPalindrom {
    public static void main(String[] args){
        MyStack<Character> stack = new MyStack<>(); //Create stack
        Scanner scan = new Scanner(System.in); //Initializes scanner
        String input = "";
        int choice;

        //Repeats program until user ends it
        do{
            //Display menu
            System.out.println("\n-----------------MAIN MENU----------------");
            System.out.println("1 – Read input string");
            System.out.println("2 – Check palindrome and display output");
            System.out.println("3 – Exit program");
            System.out.println();
            System.out.print("Enter option number: ");
            choice = scan.nextInt();
            scan.nextLine();
            System.out.println();

            //Options for methods
            switch(choice){
                //Prompts user to enter a string then stores it
                case 1:
                    System.out.print("Enter a string: ");
                    input = scan.nextLine();
                    System.out.println("String stored.");
                    break;
                //Checks for palindrome then displays the result
                case 2:
                    if(input.isEmpty()){
                        System.out.println("<Output>");
                    }else{
                        System.out.println("Entered String: "+input); //Display current stack

                        //Push characters onto stacks
                        for (char ch: input.toCharArray()){
                            stack.push(ch);
                        }
                        boolean isPalindrome = true; //Sets palindrome condition true
                        for(int i = 0; i < input.length(); i++){ //Compares characters
                            if(input.charAt(i) != stack.pop()){
                                isPalindrome = false; //Sets to false if even one character is out of place
                                break;
                            }
                        }
                        //Displays result
                        System.out.println("Judgment: "+(isPalindrome ? "Palindrome" : "Not Palindrome"));
                        break;
                    }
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
