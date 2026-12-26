public final class NotificationOutput {
    private static final String SUCCESS_FORMAT =
            "[%s -> %s] %s — %s, %s — доставлено.%n";

    private NotificationOutput() {
    }

    public static void printSuccess(String channelId, String destination, String message,
                                    User user, String displayName) {
        System.out.printf(SUCCESS_FORMAT, channelId, destination, message,
                user.getName(), displayName);
    }
}
