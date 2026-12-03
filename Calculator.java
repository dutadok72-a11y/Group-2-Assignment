/*Q5 (a)
 1. Method overloading Method overloading occurs when a class 
has two or more methods with the same name but different parameters.

class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

2. Method overriding
Method overriding occurs when a child class provides its own implementation 
of a method already defined in its parent class.

class Animal {

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
*/
class Shape {

    double area() {
        return 0;
    }

    String name() {
        return "Shape";
    }
}

/* 
class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    String name() {
        return "Circle";
    }
}

*/

/*
class Square extends Shape {

    double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }

    @Override
    String name() {
        return "Square";
    }
}
*/

/*
class Triangle extends Shape {

    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    String name() {
        return "Triangle";
    }
}

/*
class ShapeTest {

    public static void main(String[] args) {

        Circle c = new Circle(5);
        Square s = new Square(4);
        Triangle t = new Triangle(10, 6);

        System.out.println(c.name() + ": " + c.area());

        System.out.println(s.name() + ": " + s.area());

        System.out.println(t.name() + ": " + t.area());
    }
}
*/