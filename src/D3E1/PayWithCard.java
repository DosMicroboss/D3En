package D3E1;

public class PayWithCard implements IPayment{
    @Override
    public void PayType(double amount) {
        System.out.println("Payment processed using: " + amount);
    }
}
