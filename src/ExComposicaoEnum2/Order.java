package ExComposicaoEnum2;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Order {
    private Date moment;
    private OrderStatus status;

    private ArrayList<OrderItem> items = new ArrayList<OrderItem>();
    private Client client;

    public Order() {}

    public Order(Date moment, OrderStatus status, Client client) {
        this.moment = moment;
        this.status = status;
        this.client = client;
    }

    public Date getMoment() throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        return sdf.parse(String.valueOf(moment.getDate())+"/"+String.valueOf(moment.getMonth()+1)+"/"+String.valueOf(moment.getYear())+" "+ String.valueOf(moment.getHours())+":"+String.valueOf(moment.getMinutes())+":"+String.valueOf(moment.getSeconds()));
    }

    public void setMoment(Date moment) {
        this.moment = moment;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public void addItems(OrderItem item){
        items.add(item);
    }
    public void removeItems(OrderItem item){
        items.remove(item);
    }
    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
    public Double total(){
        Double value = 0.0;
        for(OrderItem item: items){
            value+=item.subTotal();
        }
        return value;
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("ORDER SUMMARY:\n");
        sb.append("Order moment: ");
        try {
            sb.append(getMoment());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        sb.append("\n");
        sb.append("Order status: ");
        sb.append(status+"\n");
        sb.append("Client: ");
        sb.append(client.getName() + " ("+client.getBirthDate()+") - "+ client.getEmail()+"\n");
        sb.append("Order items: \n");
        for (OrderItem item: items) {
            sb.append(item);
            sb.append("\n");
        }
        sb.append("Total price: $");
        sb.append(total());
        return sb.toString();
    }
}
