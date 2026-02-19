package ExHeranca;

import java.util.ArrayList;

public class Employee {
    private String name;
    private Integer hours;
    private Double valuePerHour;

    private static ArrayList<Employee> employees = new ArrayList<Employee>();
    public Employee() {
    }

    public Employee(String name, Integer hours, Double valuePerHour) {
        this.name = name;
        this.hours = hours;
        this.valuePerHour = valuePerHour;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getHours() {
        return hours;
    }

    public void setHours(Integer hours) {
        this.hours = hours;
    }

    public Double getValuePerHour() {
        return valuePerHour;
    }

    public void setValuePerHour(Double valuePerHour) {
        this.valuePerHour = valuePerHour;
    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }
    public static void addEmployee(Employee employee){
        employees.add(employee);
    }
    public Double payment(){
        return valuePerHour*hours;
    }
    public static void printEmp(){
        System.out.println("Payments:");
        for (int i = 0;i<employees.size();i++){
            System.out.println(employees.get(i).name+" - "+ employees.get(i).payment());
        }
    }
}
