package ExInterface;

public interface OnlinePayment {
    default Double paymentFee(Double amount, Integer installmentMonth){
        Double tax = 0.0;
        return amount*tax*installmentMonth;
    }
    default Double interest(Double amount, Integer months){
        Double jurors = 0.0;
        return amount*months*jurors;
    }
}
