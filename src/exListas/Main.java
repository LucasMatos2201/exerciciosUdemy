package exListas;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner entradaString = new Scanner(System.in);
        Scanner entradaDouble = new Scanner(System.in);
        RegistroFuncionarios r = new RegistroFuncionarios();
        r.registrar();
        System.out.println("-------------------------");
        r.imprimirFuncionarios();
        System.out.print("Digite o id do funcionario que você deseja dar aumento:");
        String idAumento = entradaString.nextLine();
        System.out.print("Digite a porcentagem de aumento que você deseja dar:");
        double aumento = entradaDouble.nextDouble();
        Salario s = new Salario(r.ids, r.funcionarios, r.salarios);
        s.aumentarSalario(idAumento, aumento);
        s.imprimirListaFuncionarios();
    }
}
