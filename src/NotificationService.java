import java.util.List;
import java.util.Objects;

public final class NotificationService {
    private static final String DELIVERY_ERROR_FORMAT = "%s, %s — Ошибка доставки: %s.%n";
    private static final String SKIPPED_FORMAT = "%s, %s — Пропущено.%n";
    private static final String MESSAGE_PREFIX = "Текст рассылки: ";

    public void broadcast(List<User> users, Notification notification,
                          List<NotificationChannel> channels) {
        Objects.requireNonNull(users, "Список пользователей не должен быть null.");
        Objects.requireNonNull(notification, "Уведомление не должно быть null.");
        Objects.requireNonNull(channels, "Список каналов не должен быть null.");

        String formattedMessage = notification.format();
        System.out.println(MESSAGE_PREFIX + formattedMessage);

        for (User user : users) {
            Objects.requireNonNull(user, "Пользователь не должен быть null.");

            for (NotificationChannel channel : channels) {
                Objects.requireNonNull(channel, "Канал не должен быть null.");
                String channelId = channel.id();

                if (!user.isNotificationEnabled(channelId)) {
                    System.out.printf(SKIPPED_FORMAT, user.getName(), channelId);
                    continue;
                }

                try {
                    channel.send(user, formattedMessage);
                } catch (NotificationDeliveryException exception) {
                    System.out.printf(DELIVERY_ERROR_FORMAT, user.getName(), channelId,
                            exception.getMessage());
                }
            }
        }
    }
}
