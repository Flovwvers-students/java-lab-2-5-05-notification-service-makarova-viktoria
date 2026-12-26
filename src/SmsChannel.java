public final class SmsChannel implements NotificationChannel {
    public static final String ID = "SMS";
    private static final String DISPLAY_NAME = "SMS";

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String phone = user.getPhone();

        if (phone == null || phone.isBlank()) {
            throw new NotificationDeliveryException("отсутствует номер телефона");
        }

        System.out.println("[" + id() + " -> " + phone + "] " + message + " — "
                + user.getName() + ", " + DISPLAY_NAME + " — доставлено.");
    }
}
