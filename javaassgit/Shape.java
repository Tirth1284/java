// Q22.  Write a java program that demonstrates constructor overloading in a Shape class. The program should: 
// Create a class Shape that calculates the area of different shapes using overloaded constructors.
// a.	Circle: Constructor with one parameter (radius).
// b.	Rectangle: Constructor with two parameter(length, width).
// c.	Triangle: Constructor with three parameters(base, height, unused dummy value for overloading). 
// Use a displayArea() method to print the area of the shape. Create objects using different constructors in the main method and display their areas.


class Shape {

    double area;

    
    Shape(double radius) {
        area = 3.14159 * radius * radius;
        System.out.println("Circle created with radius: " + radius);
    }

   
    Shape(double length, double width) {
        area = length * width;
        System.out.println("Rectangle created with length: " + length + " and width: " + width);
    }

   
    Shape(double base, double height, int dummy) { // dummy parameter for overloading
        area = 0.5 * base * height;
        System.out.println("Triangle created with base: " + base + " and height: " + height);
    }

   
    void displayArea() {
        System.out.println("Area: " + area);
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
       
        Shape circle = new Shape(5);
        circle.displayArea();

        Shape rectangle = new Shape(4, 6);
        rectangle.displayArea();

        Shape triangle = new Shape(3, 5, 0); 
        triangle.displayArea();
    }
}