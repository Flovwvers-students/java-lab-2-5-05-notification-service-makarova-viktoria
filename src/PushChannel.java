public final class PushChannel implements NotificationChannel {
    private static final String DISPLAY_NAME = "Push";
    public static final String ID = "PUSH";

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void send(User user, String message) {
        String destination = "userId:" + user.getId();

        NotificationOutput.printSuccess(id(), destination, message, user, DISPLAY_NAME);
    }
}
