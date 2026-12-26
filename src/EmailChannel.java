public final class EmailChannel implements NotificationChannel {
    private static final String DISPLAY_NAME = "Email";
    public static final String ID = "EMAIL";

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

        NotificationOutput.printSuccess(id(), email, message, user, DISPLAY_NAME);
    }
}
