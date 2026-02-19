package exVetor;

import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Scanner entradaInt = new Scanner(System.in);
        System.out.print("Digite quantos estudantes vão alugar quartos:");
        int n = entradaInt.nextInt();
        Aluguel aluguel = new Aluguel();
        for(int i = 0;i<n;i++){
            Estudantes estudante = new Estudantes();
            System.out.print("Digite o nome do estudante:");
            estudante.setNome(entrada.nextLine());
            System.out.print("Digite o email do estudante:");
            estudante.setEmail(entrada.nextLine());
            System.out.print("Qual quarto o estudante quer alugar:");
            int quartoEscolhido = entrada.nextInt();
            aluguel.alugar(estudante, quartoEscolhido);
        }
        aluguel.imprimir();
    }
}