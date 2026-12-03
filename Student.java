// Q3. (a) Encapsulation is an OOP concept of wrapping data (variables) and methods into a single class and restricting direct access to the data using access modifiers such as private.
// Two benefits of encapsulation:
// 1. Data security: Protects data from unauthorized or direct access.
// 2. Data control: Allows data to be accessed or modified through methods such as getters and setters.

class Student {

    // Private fields
    private String name;
    private int age;
    private double grade;

    // Constructor
    Student(String name, int age, double grade) {
        setName(name);
        setAge(age);
        setGrade(grade);
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public final void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        }
        this.name = name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age
    public final void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Invalid age");
        }
        this.age = age;
    }

    // Getter for grade
    public double getGrade() {
        return grade;
    }

    // Setter for grade
    public final void setGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Invalid grade");
        }
        this.grade = grade;
    }

    // Question (c): Check passing grade
    public boolean isPassing() {
        return grade >= 10;
    }

    // Main method to test the program
    public static void main(String[] args) {

        Student s = new Student("Group 2", 20, 15);

        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
        System.out.println("Grade: " + s.getGrade());
        System.out.println("Passing: " + s.isPassing());
    }
}
