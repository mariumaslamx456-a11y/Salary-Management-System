import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Variables
        String name;
        int id;
        double salary, bonus;

        Scanner input = new Scanner(System.in);

        // Taking Input
        System.out.print("Enter Employee ID: ");
        id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Employee Name: ");
        name = input.nextLine();

        System.out.print("Enter Employee Salary: ");
        salary = input.nextDouble();

        // Bonus Calculation
        bonus = salary * 0.20;

        // Display Output
        System.out.println("\n========== Employee Details ==========");
        System.out.println("Employee ID     : " + id);
        System.out.println("Employee Name   : " + name);
        System.out.println("Employee Salary : " + salary);
        System.out.println("Manager Bonus   : " + bonus);
        System.out.println("Total Salary    : " + (salary + bonus));
        System.out.println("======================================");
    }
}