public final class SmsSender implements NotificationSender {
    @Override
    public DeliveryChannel channel() {
        return DeliveryChannel.SMS;
    }

    @Override
    public String destinationFor(User user) throws DeliveryException {
        String phone = user.getPhone();
        if (phone == null || phone.isBlank()) {
            throw new DeliveryException("отсутствует номер телефона");
        }
        return phone;
    }
}
