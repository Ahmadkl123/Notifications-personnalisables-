public class Main {
    public static void main(String[] args) {
        // 1. Notification simple
        Notification notif1 = new NotificationSimple("Votre emprunt est confirmé.");
        afficher(notif1);

        // 2. Notification simple + SMS
        Notification notif2 = new NotificationSMS(
                                new NotificationSimple("Rappel : retour prévu demain.")
                            );
        afficher(notif2);

        // 3. Notification prioritaire + signature
        Notification notif3 = new NotificationSignee(
                                new NotificationPrioritaire(
                                    new NotificationSimple("Retard de restitution constaté.")
                                )
                            );
        afficher(notif3);

        // 4. Combinaison des 3 décorateurs
        Notification notif4 = new NotificationSignee(
                                new NotificationPrioritaire(
                                    new NotificationSMS(
                                        new NotificationSimple("Document réservé disponible.")
                                    )
                                )
                            );
        afficher(notif4);
    }

    private static void afficher(Notification n) {
        System.out.println("Contenu : " + n.contenu());
        System.out.println("Coût total : " + n.cout() + " DH");
        System.out.println("--------------------------------------------------");
    }
}