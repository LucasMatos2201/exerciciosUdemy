package ExInterface;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Scanner sc = new Scanner(System.in);
        System.out.println("Entre com os dados do contrato:");
        System.out.print("Numero:");
        Integer number = sc.nextInt();
        sc.nextLine();
        System.out.print("Data (dd/MM/yyyy):");
        String date = sc.nextLine();
        System.out.print("Valor do contrato:");
        Double value = sc.nextDouble();
        System.out.print("Entre com o numero de parcelas:");
        Integer parcelas = sc.nextInt();
        Contract contract = new Contract(number, LocalDate.parse(date,fmt),value/parcelas);
        System.out.println("Parcelas:");
        for(int i = 1;i<=parcelas;i++){
            ContractService contractService = new ContractService();
            Double valueInstallment =contractService.processContract(contract,parcelas,i)+contract.getTotalValue();
            int day=contract.getDate().getDayOfMonth();
            int month=contract.getDate().getMonthValue()+i;
            int year=contract.getDate().getYear();
            System.out.println(day+"/"+month+"/"+year+" - "+valueInstallment);
        }

    }
}
