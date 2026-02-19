package ExHeranca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("numbersemplo:");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0;i<n;i++){
            System.out.print("y/n:");
            String function = sc.nextLine();
            System.out.println("name");
            String name = sc.nextLine();
            System.out.println("hours:");
            int hours = sc.nextInt();
            sc.nextLine();
            System.out.println("Value:");
            double valuePerHour = sc.nextDouble();
            sc.nextLine();
            if (function.equals("y")){
                System.out.println("Additional:");
                Double additional = sc.nextDouble();
                sc.nextLine();
                Employee employee = new OutSorcedEmployee(name,hours,valuePerHour,additional);
                Employee.addEmployee(employee);
            }else{
                Employee employee = new Employee(name,hours,valuePerHour);
                Employee.addEmployee(employee);
            }

        }
        Employee.printEmp();
    }
}
