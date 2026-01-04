/*
Name: Ian Campbell
Class: CS3305/w03
Term: Spring 2024
Instructor: Prof.Wang
Assignment: #4
IDE: Intellij
*/

import java.util.Scanner;

public class RadixSort {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in); //initializes scanner
        int[] inputs = null;                   //Stores inputs from user
        String originalInput = "";             //Stores the original inputs
        int size = 0;
        int choice;

        //Creates a loop where it continues to operate until user specifies
        do {
            //Display menu
            System.out.println("\n---------------MAIN MENU---------------");
            System.out.println("1 – Read array size");
            System.out.println("2 – Read array values");
            System.out.println("3 – Run Radix Sort and print outputs");
            System.out.println("4 – Exit program");
            System.out.println();
            System.out.print("Enter option number: ");
            choice = scan.nextInt();
            System.out.println();

            //Methods operated depending on user's choice
            switch (choice){
                //Prompts user to enter array size and create an array of said size
                case 1:
                    System.out.print("Enter array size: ");
                    size = scan.nextInt();
                    inputs = new int[size];
                    System.out.println("Array size stored.");
                    break;
                //Confirms if an array size
                //Prompts user enter said number of positive integers then stores them
                case 2:
                    if (size == 0) {
                        System.out.println("Array empty. Please enter array size first");
                        break;
                    }
                    System.out.println("Enter "+size+" positive integers:");
                    StringBuilder original = new StringBuilder();
                    for(int i = 0; i < size; i++){      //Loop to store integers
                        inputs[i] = scan.nextInt();
                        original.append(inputs[i]);
                        if(i != size - 1){
                            original.append(", ");
                        }
                    }
                    originalInput = original.toString(); //Stores the integers as original string
                    System.out.println("Array values stored.");
                    break;
                    //Sorts the integers into least to greatest.
                case 3:
                    if (inputs == null || inputs.length == 0) {  //Checks if array exists or is empty
                        System.out.println("Array is empty. Please input values first.");
                        break;
                    }
                    // Run Radix Sort
                    radixSort(inputs);

                    // Display result
                    System.out.println("Array values before sorting: " + originalInput);
                    System.out.print("Array values after sorting:  ");
                    for (int i = 0; i < inputs.length; i++) {
                        System.out.print(inputs[i]);
                        if (i != inputs.length - 1) System.out.print(", ");
                    }
                    System.out.println();
                    break;
                //Ends program
                case 4:
                    System.out.println("Exiting program...");
                    break;
                //Prompts user to enter an option from the menu
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }while(choice != 4);
    }

    //Method to sort the integers in the array
    public static void radixSort(int[] array){
        Queue<Integer>[] containers = new Queue[10]; //Stores the array into Queue
        for(int i = 0; i < 10; i++){
            containers[i] = new Queue<>();
        }

        int maxDigits = getMaxDigits(array); //Checks array for the largest number
        int divisor = 1;
        for(int a = 0; a < maxDigits; a++) {  //sorts the array based on the largest number
            for (int number : array) {
                int digit = extractDigit(number, divisor);
                containers[digit].enqueue(number);
            }

            int index = 0;
            for (Queue<Integer> container : containers) {
                while (!container.isEmpty()) {
                    array[index++] = container.dequeue();
                }
            }
            divisor *= 10;
        }
    }

    //Searches and retrieves the largest number
    public static int getMaxDigits(int[] array){
        int max = array[0];
        for(int num : array){
            if(num > max) max = num;
        }
        return countDigits(max);
    }

    //Counts number of digits in a number
    public static int countDigits(int n){
        if(n == 0){
            return 1;
        }
        int count = 0;
        while(n > 0){
            n /= 10;
            count++;
        }
        return count;
    }

    //Extracts digits in a specific column such as tens or hundreds
    public static int extractDigit(int n, int d){
        return (n/d) % 10;
    }

}
