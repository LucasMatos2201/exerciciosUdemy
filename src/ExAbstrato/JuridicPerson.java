package ExAbstrato;

public class JuridicPerson extends Person{
    private Integer numberOfEmployees;

    public JuridicPerson() {
    }

    public JuridicPerson(String name, Double annualIncome, Integer numberOfEmployees) {
        super(name, annualIncome);
        this.numberOfEmployees = numberOfEmployees;
    }

    public Integer getNumberOfEmployees() {
        return numberOfEmployees;
    }

    public void setNumberOfEmployees(Integer numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }
    @Override
    public double tax(){
        if (numberOfEmployees>10){
            return getAnnualIncome()*14/100;
        }else{
            return getAnnualIncome()*16/100;
        }
    }
}
