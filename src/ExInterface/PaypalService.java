package ExInterface;

public class PaypalService implements OnlinePayment{
    public Double paymentFee(Double amount, Integer installmentMonth){
        Double tax = 0.01;
        return amount*tax*installmentMonth;
    }
    public Double interest(Double amount, Integer months){
        Double jurors = 0.02;
        return amount*jurors;
    }
}
