package D3E4;

public class SmsSender implements INotification{
    @Override
    public void SendNotification(String message) {
        System.out.println("SMS sent: " + message);
    }
}
