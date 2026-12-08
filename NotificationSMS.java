public class NotificationSMS extends DecorateurNotification {
    public NotificationSMS(Notification notification) {
        super(notification);
    }

    @Override
    public String contenu() {
        return "[Envoi SMS] " + super.contenu();
    }

    @Override
    public double cout() {
        return super.cout() + 1.0;
    }
}