package D3E1;

public class EmailNotification implements INotification{

    @Override
    public void sendNotification(String message) {
        System.out.println("Confirmation email sent to:  " + message);
    }
}
