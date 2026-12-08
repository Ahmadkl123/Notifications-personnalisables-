public class NotificationSimple implements Notification {
    private String message;

    public NotificationSimple(String message) {
        this.message = message;
    }

    @Override
    public String contenu() {
        return message;
    }

    @Override
    public double cout() {
        return 0.0;
    }
}