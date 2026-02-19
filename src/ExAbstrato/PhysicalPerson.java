package ExAbstrato;

public class PhysicalPerson extends Person{
    private double healthCusts;

    public PhysicalPerson() {
    }

    public PhysicalPerson(String name, Double annualIncome, double healthCusts) {
        super(name, annualIncome);
        this.healthCusts = healthCusts;
    }

    public double getHealthCusts() {
        return healthCusts;
    }

    public void setHealthCusts(double healthCusts) {
        this.healthCusts = healthCusts;
    }

    @Override
    public double tax(){
        if (healthCusts>0){
            if (getAnnualIncome()<20000){
                return getAnnualIncome()*15/100 - healthCusts*0.5;
            }else{
                return getAnnualIncome()*25/100 - healthCusts+0.5;
            }
        }else{
            if (getAnnualIncome()<20000){
                return getAnnualIncome()*15/100;
            }else{
                return getAnnualIncome()*25/100;
            }
        }
    }
}
