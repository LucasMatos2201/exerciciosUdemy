package exVetor;

public class Aluguel {
    private final String[] quartos = new String[10];

    public String alugar(Estudantes estudante, int quartoEscolhido) {
        if (quartoEscolhido >= 0 && quartoEscolhido <= 10) {
            quartos[quartoEscolhido] = estudante.getNome();
        } else {
            return "Numero de quarto invalido!";
        }
        return "Quarto alugado";
    }

    public int contador;

    public void imprimir() {
        for (int i = 0; i < quartos.length; i++) {
            if (quartos[i] != null) {
                contador += 1;
            }
        }
        int[] quartosAlugados = new int[contador];
        contador = 0;
        for (int i = 0; i < quartos.length; i++) {
            if (quartos[i] != null) {
                quartosAlugados[contador] = i;
                contador += 1;
            }
        }
        System.out.print("Quartos alugados:");
        for(int i = 0;i<quartosAlugados.length;i++){System.out.print(quartosAlugados[i]+",");}System.out.print(" moradores:");
    }
}
