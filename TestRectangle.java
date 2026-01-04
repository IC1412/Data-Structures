//Name: Ian Campbell
//Class: CS3305/w03
//Term: Spring 2024
//Instructor: Prof.Wang
//Assignment: #1
//IDE: Intellij

import java.util.Scanner;

public class TestRectangle {
    public static void main(String[] args){
        Rectangle myRectangle = new Rectangle();
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter width");
        double width = scan.nextDouble();
        System.out.println("Enter height");
        double height = scan.nextDouble();

        Rectangle yourRectangle = new Rectangle(width, height);

        System.out.println("myRectangle:");
        System.out.println("------------");
        System.out.println("Width: "+myRectangle.getWidth());
        System.out.println("Height: "+myRectangle.getHeight());
        System.out.println("Area: "+myRectangle.getArea());
        System.out.println("Perimeter: "+myRectangle.getPerimeter());
        System.out.println();
        myRectangle.printRectangle("myRectangle");
        System.out.println();

        System.out.println("yourRectangle:");
        System.out.println("------------");
        System.out.println("Width: "+yourRectangle.getWidth());
        System.out.println("Height: "+yourRectangle.getHeight());
        System.out.println("Area: "+yourRectangle.getArea());
        System.out.println("Perimeter: "+yourRectangle.getPerimeter());
        System.out.println();
        yourRectangle.printRectangle("yourRectangle");

    }
}
