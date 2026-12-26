public interface NotificationSender {
    DeliveryChannel channel();
    String destinationFor(User user) throws DeliveryException;
}
