import java.util.Scanner;

class Employee {

    String name;
    int id;
    double salary;

    void getData() {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Employee Name: ");
        name = input.nextLine();

        System.out.print("Enter Employee Salary: ");
        salary = input.nextDouble();
    }
}

class Manager extends Employee {

    double bonus;

    void calculateBonus() {

        bonus = salary * 0.20;
    }

    void display() {

        System.out.println("\n========== Employee Details ==========");
        System.out.println("Employee ID     : " + id);
        System.out.println("Employee Name   : " + name);
        System.out.println("Employee Salary : " + salary);
        System.out.println("Manager Bonus   : " + bonus);
        System.out.println("Total Salary    : " + (salary + bonus));
        System.out.println("======================================");
    }
}

public class Main {

    public static void main(String[] args) {

        Manager m = new Manager();

        m.getData();
        m.calculateBonus();
        m.display();
    }
}
