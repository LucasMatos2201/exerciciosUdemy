package ExInterface;

public class Installment {
    private Integer dueDate;
    private Double amount;

    public Installment() {
    }

    public Installment(Integer dueDate, Double amount) {
        this.dueDate = dueDate;
        this.amount = amount;
    }

    public Integer getDueDate() {
        return dueDate;
    }

    public void setDueDate(Integer dueDate) {
        this.dueDate = dueDate;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}