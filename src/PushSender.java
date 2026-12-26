public final class PushSender implements NotificationSender {
    @Override
    public DeliveryChannel channel() {
        return DeliveryChannel.PUSH;
    }

    @Override
    public String destinationFor(User user) {
        return "userId:" + user.getId();
    }
}
