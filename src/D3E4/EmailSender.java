package D3E4;

public class EmailSender implements INotification{
    @Override
    public void SendNotification(String message) {
        System.out.println("Email: " + message);
    }
}
