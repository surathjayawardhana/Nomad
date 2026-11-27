package q02;

public class SmsNotification extends Notification{
    @Override
    public void send() {
        System.out.println("Sending an sms");
    }
}
