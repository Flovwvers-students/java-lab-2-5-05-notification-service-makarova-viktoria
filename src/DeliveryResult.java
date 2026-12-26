public record DeliveryResult(String userName, DeliveryChannel channel,
                             DeliveryStatus status, String destination, String message) {
}
