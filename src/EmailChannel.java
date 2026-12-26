public final class EmailChannel implements NotificationChannel {
    public static final String ID = "EMAIL";
    private static final String DISPLAY_NAME = "Email";

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String email = user.getEmail();

        if (email == null || email.isBlank()) {
            throw new NotificationDeliveryException("отсутствует адрес электронной почты");
        }

        System.out.println("[" + id() + " -> " + email + "] " + message + " — "
                + user.getName() + ", " + DISPLAY_NAME + " — доставлено.");
    }
}
