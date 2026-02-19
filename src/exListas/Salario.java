package exListas;

import java.util.ArrayList;

public class Salario extends RegistroFuncionarios {
    public Salario(ArrayList<String> ids, ArrayList<String> funcionarios, ArrayList<Double> salarios) {
        super(ids, funcionarios, salarios);
    }

    public void aumentarSalario(String id, double aumento){
        if (!ids.contains(id)){
                System.out.println("Id não existente!");
                return;
        }else{
            int posicao =ids.indexOf(id);
            ArrayList<Double> salariosBase =getSalarios();
            double salarioBase = salariosBase.get(posicao);
            double salarioAumentado = salarioBase+ salarioBase*aumento/100;
            salariosBase.remove(posicao);
            salariosBase.add(posicao,salarioAumentado);
            setSalarios(salariosBase);
        }


    }
    public void imprimirListaFuncionarios(){
        for (int i =0;i<funcionarios.size();i++) {

            System.out.print("Id:"+ids.get(i)+",");
            System.out.print("Nome:"+funcionarios.get(i)+",");
            System.out.println("Salario:"+salarios.get(i));
        }
    }
}
