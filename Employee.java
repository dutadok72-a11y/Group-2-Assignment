/*Q4 (a) A field is a variable declared inside a class but outside its methods.
There are two common types:
Static field
A static field belongs to the class itself.
It is shared by all objects created from that class.
 It is declared using the keyword static.
class Student {
static String university = "ULK";
}
2. Instance field
- An instance field belongs to an individual object.
- Every object has its own separate copy.
- It is declared without the static keyword.

class Student {
    String name;
}
    Q4 (b) 1 Using super in a constructor

    class Animal {
    Animal(String name) {
        System.out.println("Animal name: " + name);
    }
}

class Dog extends Animal {

    Dog() {
        super("Bobby");
    }
}

2. Using super in a method

class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    void sound() {
        super.sound();

        System.out.println("Dog barks");
    }
}
   */
  /*
  1. Meaning of super
The keyword super in Java is used in a child class to refer to its immediate parent class.

It is mainly used in two ways:

(i) Using super in a constructor
super() is used to call the constructor of the parent class from the child class.
class Employee {

    Employee(String name) {
        System.out.println("Employee name: " + name);
    }
}

class Manager extends Employee {

    Manager(String name) {
        super(name);
    }
} 
   (ii) Using super in a method
super is used to call a method defined in the parent class from the child class.

class Employee {

    void display() {
        System.out.println("I am an Employee");
    }
}

class Manager extends Employee {

    void display() {

        super.display();

        System.out.println("I am a Manager");
    }
}
*/
  
//Q4 (c) Write a class Employee

    class Employee {

    protected String name;
    protected double baseSalary;

    // Constructor
    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Method to return monthly pay
    public double monthlyPay() {
        return baseSalary;
    }

    // Method to display employee details
    public void describe() {
        System.out.println(name + ": " + monthlyPay());
    }
}
// (d)
class Manager extends Employee {

    // Extra field
    private double bonus;

    // Constructor
    public Manager(String name, double baseSalary, double bonus) {

        super(name, baseSalary);

        this.bonus = bonus;
    }

    // Overriding monthlyPay()
    @Override
    public double monthlyPay() {

        return super.monthlyPay() + bonus;
    }
}


// (e)

class Intern extends Employee {

    // Constructor
    public Intern(String name, double baseSalary) {

        super(name, baseSalary);

    }

    // Overriding the parent's method
    @Override
    public double monthlyPay() {

        return baseSalary / 2;

    }
}