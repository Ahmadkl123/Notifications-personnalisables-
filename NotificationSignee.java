public class NotificationSignee extends DecorateurNotification {
    public NotificationSignee(Notification notification) {
        super(notification);
    }

    @Override
    public String contenu() {
        return super.contenu() + "\n-- Cordialement, La Médiathèque Universitaire UPF.";
    }

    @Override
    public double cout() {
        return super.cout() + 0.0;
    }
}