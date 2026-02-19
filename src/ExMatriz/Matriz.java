package ExMatriz;


import java.util.Random;
import java.util.Scanner;

public class Matriz {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Linhas:");
        int m = entrada.nextInt();
        System.out.print("Colunas:");
        int n = entrada.nextInt();
        int [][] matriz = new int[m][n];
        Random random = new Random();
        for (int i=0;i< matriz.length;i++){
            for (int j=0;j<matriz[i].length;j++){
                matriz[i][j] = random.nextInt(11);
//                System.out.println(matriz[i][j]+" ");
                System.out.printf("%-4d", matriz[i][j]);
            }
            System.out.println();
        }
        System.out.print("Digite um numero da matriz:");
        int x = entrada.nextInt();
        for (int i=0;i< matriz.length;i++){
            for (int j=0;j<matriz[i].length;j++) {
                if (matriz[i][j]==x){
                    try{
                        System.out.println("Esquerda:"+matriz[i][j-1]);
                    }catch (Exception e){
                        System.out.println("Esquerda:não tem");
                    }try{
                        System.out.println("Cima:"+matriz[i-1][j]);
                    }catch (Exception e){
                        System.out.println("Cima:não tem");
                    }try{
                        System.out.println("Direita:"+matriz[i][j+1]);
                    }catch (Exception e){
                        System.out.println("Direita:não tem");
                    }try{
                        System.out.println("Abaixo:"+matriz[i+1][j]);
                    }catch (Exception e){
                        System.out.println("Abaixo:não tem");
                    }
                    System.out.println();
                }
            }
        }
    }
}
