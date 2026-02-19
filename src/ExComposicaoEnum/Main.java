package ExComposicaoEnum;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What's your name? ");
        String name = scanner.nextLine();
        System.out.print("What's your departament?");
        String departament = scanner.nextLine();
        System.out.print("What´s your level?");
        WorkerLevel level = WorkerLevel.valueOf(scanner.nextLine());
        System.out.print("What´s your base salary?");
        double baseSalary = scanner.nextDouble();
        Worker worker = new Worker(name, level, baseSalary);
        System.out.print("How many contracts do you want add?");
        int n = scanner.nextInt();
        for(int i = 0;i<n;i++){
            System.out.println("Enter with contract'datas:");
            scanner.nextLine();
            System.out.print("Type the date (DD/MM/YYYY):");
            String data = scanner.nextLine();
            DateTimeFormatter ftmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate date = LocalDate.parse(data, ftmt);
            System.out.print("Type the value per hour:");
            double valuePerHour = scanner.nextDouble();
            System.out.println("Type the quantity of hours workeds:");
            int hours = scanner.nextInt();
            worker.addContract(date, valuePerHour, hours);
        }
        System.out.println();
        System.out.print("Type the month that do you want know your salary(:");
        int monthWorked = scanner.nextInt();
        System.out.print("Now, type the year:");
        int yearWorked = scanner.nextInt();
        System.out.println(worker);
        System.out.println("Salary received:"+worker.income(yearWorked,monthWorked));


    }
}
