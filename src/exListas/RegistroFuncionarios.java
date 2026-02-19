package exListas;
import java.util.ArrayList;
import java.util.Scanner;
public class RegistroFuncionarios {
    Scanner entradaInt = new Scanner(System.in);
    Scanner entradaString = new Scanner(System.in);
    ArrayList<String> ids = new ArrayList<>();
    ArrayList<String> funcionarios = new ArrayList<>();
    ArrayList<Double> salarios = new ArrayList<>();

    public RegistroFuncionarios() {
    }

    public ArrayList<Double> getSalarios() {
        return salarios;
    }

    public void setSalarios(ArrayList<Double> salarios) {
        this.salarios = salarios;
    }

    public void registrar() {
        System.out.print("Quantos funcionários serão registrados? ");
        int n = entradaInt.nextInt();
        for (int i = 0;i<n;i++){
            System.out.print("Digite o id do funcionário:");
            String id = entradaString.nextLine();
            for(String a: ids){
                if (a.equals(id)){
                    System.out.print("Id já existente! Tente novamente:");
                    id = entradaString.nextLine();
                }
            }
            ids.add(id);
            System.out.print("Digite o nome do funcionário:");
            funcionarios.add(entradaString.nextLine());
            System.out.print("Digite o salário do funcionário:");
            salarios.add(entradaInt.nextDouble());
            System.out.println("");
        }
    }

    public RegistroFuncionarios(ArrayList<String> ids, ArrayList<String> funcionarios, ArrayList<Double> salarios) {
        this.ids = ids;
        this.funcionarios = funcionarios;
        this.salarios = salarios;
    }
    public void imprimirFuncionarios(){
        for (int i =0;i<funcionarios.size();i++) {
            System.out.println("Empregado #"+(i+1)+":");
            System.out.println("Id:"+ids.get(i));
            System.out.println("Nome:"+funcionarios.get(i));
            System.out.println("Salario:"+salarios.get(i));
        }
    }
}
