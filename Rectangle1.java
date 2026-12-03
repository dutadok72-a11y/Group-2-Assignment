/* Q2. (a) Name: A constructor must have the same name as the class,
 while an ordinary method can have any valid name.
Return type: A constructor has no return type, 
while an ordinary method must have a return type, such as void, int or String. */

//(B)
public class Rectangle1 {

    double width;
    double height;

    // First constructor: Default rectangle (1 × 1)
    Rectangle1() {
        this(1, 1);
    }

    // Second constructor: Square
    Rectangle1(double side) {
        this(side, side);
    }

    // Third constructor: Width and height
    Rectangle1(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Calculate area
    double area() {
        return width * height;
    }

    // Calculate perimeter
    double perimeter() {
        return 2 * (width + height);
    }

    // Scale both dimensions equally
    void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    // Scale width and height differently
    void scale(double fx, double fy) {
        width = width * fx;
        height = height * fy;
    }

    // Main method
    public static void main(String[] args) {

        // Creating three objects
        Rectangle1 r1 = new Rectangle1();
        Rectangle1 r2 = new Rectangle1(5);
        Rectangle1 r3 = new Rectangle1(4, 6);

        System.out.println("Rectangle 1:");
        System.out.println("Area: " + r1.area());
        System.out.println("Perimeter: " + r1.perimeter());

        System.out.println("\nRectangle 2:");
        System.out.println("Area: " + r2.area());
        System.out.println("Perimeter: " + r2.perimeter());

        System.out.println("\nRectangle 3:");
        System.out.println("Area: " + r3.area());
        System.out.println("Perimeter: " + r3.perimeter());

        // Testing scale methods
        r3.scale(2);

        System.out.println("\nAfter scale(2):");
        System.out.println("Width: " + r3.width);
        System.out.println("Height: " + r3.height);

        r3.scale(2, 3);

        System.out.println("\nAfter scale(2, 3):");
        System.out.println("Width: " + r3.width);
        System.out.println("Height: " + r3.height);
    }
}
