public class NotificationPrioritaire extends DecorateurNotification {
    public NotificationPrioritaire(Notification notification) {
        super(notification);
    }

    @Override
    public String contenu() {
        return "[URGENT - PRIORITAIRE] " + super.contenu();
    }

    @Override
    public double cout() {
        return super.cout() + 0.50;
    }
}