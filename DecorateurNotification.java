public abstract class DecorateurNotification implements Notification {
    protected Notification notificationDecoree;

    public DecorateurNotification(Notification notification) {
        this.notificationDecoree = notification;
    }

    @Override
    public String contenu() {
        return notificationDecoree.contenu();
    }

    @Override
    public double cout() {
        return notificationDecoree.cout();
    }
}