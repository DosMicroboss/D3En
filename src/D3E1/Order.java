package D3E1;

public class Order {
    private String productName;
    private int qty;
    private double price;

    public Order(String productName, int qty, double price){
        this.productName=productName;
        this.qty=qty;
        this.price=price;
    }

    public double calculateTotalPrice(int qty, double price){
        // Рассчет стоимости с учетом скидок
        return qty * price;
    }
}
