package ExFile;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Type the file path:");
        String strPath = sc.nextLine();
        File path = new File(strPath);
        ArrayList<Product> listOfProducts = new ArrayList<Product>();
        ArrayList<String[]> products = new ArrayList<String[]>();
        try (BufferedReader br = new BufferedReader(new FileReader(strPath))){
            while (br.readLine()!=null){
                String line = br.readLine();
                products.add(line.split(","));
            }
            for (int i = 0;i<products.size();i++){
                String name = products.get(i)[0];
                Double price = Double.parseDouble(products.get(i)[1]);
                Integer quantity = Integer.parseInt(products.get(i)[2]);
                Product product = new Product(name, price, quantity);
                listOfProducts.add(product);
            }
            new File(path.getParent()+ "\\out").mkdir();
            File newFile =new File(path.getParent()+"\\out\\summary.csv");
            newFile.createNewFile();
            BufferedWriter bw = new BufferedWriter(new FileWriter(newFile));
            for (Product p: listOfProducts){
                bw.write(p.getName()+","+p.totalValue());
                bw.newLine();
            }
        }catch (IOException e){
            e.printStackTrace();
        }finally {
            sc.close();
        }
    }
}

