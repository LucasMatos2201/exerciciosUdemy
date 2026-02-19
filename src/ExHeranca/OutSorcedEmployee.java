package ExHeranca;

public class OutSorcedEmployee extends Employee{
    private Double additionalCharge;
    public OutSorcedEmployee(String name, Integer hours, Double valuePerHour, Double additionalCharge) {
        super(name, hours, valuePerHour);
        this.additionalCharge =additionalCharge;

    }

    public OutSorcedEmployee() {

    }

    public Double getAdditionalCharge() {
        return additionalCharge;
    }

    public void setAdditionalCharge(Double additionalCharge) {
        this.additionalCharge = additionalCharge;
    }
    @Override
    public Double payment(){
        return super.payment()+additionalCharge+(additionalCharge*0.1);
    }
}
