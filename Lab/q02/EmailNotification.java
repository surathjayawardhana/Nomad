package q02;

public class EmailNotification extends Notification {
    @Override
    public void send() {
        System.out.println("Sending an email");
    }
}
