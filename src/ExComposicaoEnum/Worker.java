package ExComposicaoEnum;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Worker {
    private String name;
    private WorkerLevel level;
    private Double baseSalary;

    private ArrayList<HourContract> contracts = new ArrayList<>();
    public Worker() {
    }

    public Worker(String name, WorkerLevel level, Double baseSalary) {
        this.name = name;
        this.level = level;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public WorkerLevel getLevel() {
        return level;
    }

    public void setLevel(WorkerLevel level) {
        this.level = level;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public ArrayList<HourContract> getContracts() {
        return contracts;
    }
    public void addContract(LocalDate date, double valuePerHours, int hours){
        this.contracts = contracts;
        contracts.add(new HourContract(date,valuePerHours,hours));

    }


    public void removeContract(){

    }
    public Double income(int year, int month){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(("yyyy-M"));
        String data=year+"-"+month;
        double value = baseSalary;
        for(HourContract c : contracts){

            if (c.getDate().format(formatter).equals(data)){
                value+=c.totalValue();
            }
        }
        return value;
    }

    @Override
    public String toString() {
        return "Worker{" +
                "name='" + name + '\'' +
                ", level=" + level +
                '}';
    }
}
