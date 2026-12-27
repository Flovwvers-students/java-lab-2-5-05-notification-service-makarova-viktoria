public final class SmsChannel implements NotificationChannel {
    private static final String DISPLAY_NAME = "SMS";
    public static final String ID = "SMS";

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

        NotificationOutput.printSuccess(id(), phone, message, user, DISPLAY_NAME);
    }
}
