//Name: Ian Campbell
//Class: CS3305/w03
//Term: Spring 2024
//Instructor: Prof.Wang
//Assignment: #1
//IDE: Intellij

public class Rectangle {
    private double width;
    private double height;
    public Rectangle(){
        this.width = 1.00;
        this.height = 1.00;
    }
    public Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }
    public double getHeight() {
        return height;
    }
    public double getArea(){
        return width * height;
    }
    public double getPerimeter(){
        return 2*(width+height);
    }
    public void printRectangle(String objectName){
        System.out.println("Rectangle "+objectName+" is "+width+" units wide and "+height+" units high.");
    }
}
