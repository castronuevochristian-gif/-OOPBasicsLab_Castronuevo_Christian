/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OOPBasicsLab.java;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class OOPBasicsLab {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
       
        // Activity 1
        
        System.out.println(" ACTIVITY 1: Student Class ");
        Student s1 = new Student("Jamie", 20, 89.5);
        Student s2 = new Student("Appol", 21, 92.0);
        s1.displayInfo();
        s2.displayInfo();

        
        // Activity 2
       
        System.out.println("\n ACTIVITY 2: Encapsulation ");
        StudentEncapsulated s3 = new StudentEncapsulated("Arkibald", 19, 85.0);
        s3.displayInfo();
        s3.setGrade(90.5);
        System.out.println("Updated grade for " + s3.getName() + ": " + s3.getGrade());

        // Activity 3
       
        System.out.println("\n ACTIVITY 3: Vehicle Class ");
        Vehicle car = new Vehicle("Misyubibi", "Lancer", 60.0);
        Vehicle motorcycle = new Vehicle("Dahon(Honda)", "Pindot(click) ", 40.0);
        car.displayStatus();
        car.accelerate(20);
        car.displayStatus();
        motorcycle.displayStatus();
        motorcycle.accelerate(15);
        motorcycle.displayStatus();

        
        //Activity 4        
       
        System.out.println("\n ACTIVITY 4: Bank Account ");
        System.out.print("Enter account holder name: ");
        String name = input.nextLine();

        BankAccount account = new BankAccount(name, 0.0);

        int choice;
        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = input.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = input.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    account.displayBalance();
                    break;
                case 4:
                    System.out.println("Exiting Bank Simulation...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        input.nextLine(); // consume newline

        
        // Activity 5
       
        System.out.println("\n ACTIVITY 5: Circle Geometry ");
        Circle c1 = new Circle(5.0);
        Circle c2 = new Circle(7.5);
        c1.displayDetails();
        c2.displayDetails();

        input.close();
    }
}
    