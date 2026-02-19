package ExComposicaoEnum2;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner scanner = new Scanner(System.in);
        String negrito = "\033[1m";
        String reset = "\033[0m";
        System.out.println(negrito+"Enter client data:"+reset);
        System.out.print("Name:");
        String name = scanner.nextLine();
        System.out.print("Email:");
        String email = scanner.nextLine();
        System.out.print("Birth date (DD/MM/YYYY):");
        String birthDate1 = scanner.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date birthDate = sdf.parse(birthDate1);
        Client client =  new Client(name, email, birthDate);
        System.out.println(negrito+"Enter order data:"+reset);
        System.out.print("Status:");
        String statusValue = scanner.nextLine();
        OrderStatus status = OrderStatus.valueOf(statusValue);
        Date date1 = new Date();
        Order order = new Order(date1, status, client);
        System.out.print("How many items to this order?");
        int quantity = Integer.parseInt(scanner.nextLine());
        for (int i = 1;i<=quantity;i++){
            System.out.println(negrito+"Enter #"+i+" item data:"+reset);
            System.out.print("Product name:");
            String productName = scanner.nextLine();
            System.out.print("Product price:");
            Double productPrice = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Quantity:");
            int productQuantity = scanner.nextInt();
            scanner.nextLine();
            Product product = new Product(productName, productPrice);
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(productQuantity);
            order.addItems(orderItem);
        }
        System.out.println(order);



        scanner.close();
    }
}
