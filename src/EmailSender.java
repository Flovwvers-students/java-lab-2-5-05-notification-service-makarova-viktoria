public final class EmailSender implements NotificationSender {
    @Override
    public DeliveryChannel channel() {
        return DeliveryChannel.EMAIL;
    }

    @Override
    public String destinationFor(User user) throws DeliveryException {
        String email = user.getEmail();
        if (email == null || email.isBlank()) {
            throw new DeliveryException("отсутствует адрес электронной почты");
        }
        return email;
    }
}
