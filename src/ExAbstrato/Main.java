package ExAbstrato;

import java.util.ArrayList;
import java.util.Scanner;

import static java.lang.String.format;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> persons = new ArrayList<Person>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of tax payers:");
        int payers = sc.nextInt();
        sc.nextLine();
        for (int i = 1;i<=payers;i++){
            System.out.printf("Tax payer #%d data:",i);
            System.out.println();
            System.out.print("Individual or company (i/c)?");
            String type = sc.nextLine();
            System.out.print("Name:");
            String name = sc.nextLine();
            System.out.print("Annual income:");
            Double annualIncome = sc.nextDouble();
            sc.nextLine();
            if (type.equals("i")){
                System.out.print("Health custs:");
                double healthCusts = sc.nextDouble();
                sc.nextLine();
                persons.add(new PhysicalPerson(name,annualIncome,healthCusts));
            }else{
                System.out.print("Number of employees:");
                int numberOfEmployees = sc.nextInt();
                sc.nextLine();
                persons.add(new JuridicPerson(name,annualIncome,numberOfEmployees));
            }

        }
        System.out.println("TAXES PAID:");
        double sum=0;
        for(Person p: persons){
            System.out.println(p.getName()+": $"+String.format("%.2f",p.tax()));
            sum+=p.tax();
        }
        System.out.println("TOTAL TAXES: $"+sum);
    }
}
