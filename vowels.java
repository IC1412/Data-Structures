//Name: Ian Campbell
//Class: CS3305/w03
//Term: Spring 2024
//Instructor: Prof.Wang
//Assignment: #1
//IDE: Intellij

import java.util.Objects;
import java.util.Scanner;

public class vowels {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        String input = "";
        int choice;
        do{
            System.out.println("-----MAIN MENU-----");
            System.out.println("1. Read input string");
            System.out.println("2. Compute number of vowels");
            System.out.println("3. Exit program");
            System.out.println("Enter option number:");
            choice = scan.nextInt();
            scan.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Enter your string:");
                    input = scan.nextLine();
                    System.out.println("You entered string: "+input);
                    System.out.println();
                    break;
                case 2:
                    if(Objects.equals(input, "")){
                        System.out.println("No input string found.");
                    }else{
                        int vowelCount = countVowels(input);
                        System.out.println("Number of vowels: "+vowelCount);
                    }
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Ending program...");
            }

        }while(choice != 3);
    }
    public static int countVowels(String str){
        int count = 0;
        for(char ch: str.toLowerCase().toCharArray()){
            if ("aeiou".indexOf(ch) !=-1){
                count++;
            }
        }
        return count;
    }
}
