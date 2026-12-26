public final class PushChannel implements NotificationChannel {
    public static final String ID = "PUSH";
    private static final String DISPLAY_NAME = "Push";

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void send(User user, String message) {
        String destination = "userId:" + user.getId();

        System.out.println("[" + id() + " -> " + destination + "] " + message + " — "
                + user.getName() + ", " + DISPLAY_NAME + " — доставлено.");
    }
}
