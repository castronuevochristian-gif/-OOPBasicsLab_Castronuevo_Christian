/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package OOPBasicsLab.java;

/**
 *
 * @author User
 */

//ACT 1
public class Student {
    
 
    // Attributes
    String name;
    int age;
    double grade;  

    // Constructor
    public Student(String n, int a, double g) {
        name = n;
        age = a;
        grade = g;
    }

    // Method to display info
    public void displayInfo() {
        System.out.println("\nStudent Information:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }
}
class StudentEncapsulated {
    private String name;
    private int age;
    private double grade;

    // Constructor
    public StudentEncapsulated(String n, int a, double g) {
        name = n;
        age = a;
        grade = g;
    }

    // Getters and Setters
    public void setName(String n) { name = n; }
    public void setAge(int a) { age = a; }
    public void setGrade(double g) { grade = g; }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGrade() { return grade; }

    // Display info
    public void displayInfo() {
        System.out.println("\nStudent Information (Encapsulated):");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }
}

class Vehicle {
    String brand;
    String model;
    double speed;

    // Constructor
    public Vehicle(String b, String m, double s) {
        brand = b;
        model = m;
        speed = s;
    }

    // Accelerate method
    public void accelerate(double increment) {
        speed += increment;
    }

    // Display method
    public void displayStatus() {
        System.out.println("\nVehicle Status:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Speed: " + speed + " km/h");
    }
}


class BankAccount {
    String accountHolder;
    double balance;

    // Constructor
    public BankAccount(String h, double b) {
        accountHolder = h;
        balance = b;
    }

    // Methods
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void displayBalance() {
        System.out.println("Balance: " + balance);
    }
}


class Circle {
    double radius;

    // Constructor
    public Circle(double r) {
        radius = r;
    }

    // Methods
    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    public void displayDetails() {
        System.out.println("\nCircle Details:");
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + getArea());
        System.out.println("Circumference: " + getCircumference());
    }
}

