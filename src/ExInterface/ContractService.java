package ExInterface;

public class ContractService {
    public Double processContract(Contract contract, Integer months, Integer installmentMonth){
        Double totalValue = contract.getTotalValue();
        Installment installment = new Installment(contract.getDate().getMonthValue()+months, totalValue);
        contract.addInstallments(installment);
        OnlinePayment payment = new PaypalService();
        Double parcela=
                payment.paymentFee(installment.getAmount(),installmentMonth)+ payment.interest(payment.paymentFee(installment.getAmount(), installmentMonth)
                                + installment.getAmount(),
                        installment.getDueDate()
            );
        return parcela;
    }
}
