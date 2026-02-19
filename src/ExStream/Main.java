package ExStream;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter full file path:");
        String path = sc.nextLine();
        List<Employee> employees = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))){
            String line;
            while ((line= br.readLine())!=null){
                if (line.trim().isEmpty()) continue;
                String[] all = line.split(",");
                String name = all[0];
                String email = all[1];
                Double salary = Double.parseDouble(all[2]);
                Employee employee = new Employee(name,email,salary);
                employees.add(employee);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.print("Enter salary:");
        Double salary = sc.nextDouble();
        //Comparator<String> comparator = (s1, s2) -> s1.toUpperCase().compareTo(s2.toUpperCase());
        System.out.println("Email of people whose salary is more than "+salary+":");
        List<String> emails = employees.stream().filter(x -> x.getSalary()>salary).map(Employee::getEmail).toList();
                       // .map((x,) -> comparator.compare(x.getName(), y));
        emails.reversed().forEach(System.out::println);
        double sum = employees.stream()
                .filter(e -> e.getName().charAt(0) == 'A')
                .mapToDouble(Employee::getSalary)
                .sum();
        System.out.println("Sum of salary of people whose name starts with 'A': "+sum);
        sc.close();
    }


}
