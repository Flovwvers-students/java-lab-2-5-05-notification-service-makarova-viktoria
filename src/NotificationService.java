import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class NotificationService {
    private final Map<DeliveryChannel, NotificationSender> senders;

    public NotificationService(List<NotificationSender> availableSenders) {
        Objects.requireNonNull(availableSenders, "Список отправителей не должен быть null.");
        Map<DeliveryChannel, NotificationSender> configuredSenders =
                new EnumMap<>(DeliveryChannel.class);
        for (NotificationSender sender : availableSenders) {
            Objects.requireNonNull(sender, "Отправитель не должен быть null.");
            NotificationSender previous = configuredSenders.put(sender.channel(), sender);
            if (previous != null) {
                throw new IllegalArgumentException("Для канала " + sender.channel()
                        + " задано несколько отправителей.");
            }
        }
        this.senders = Map.copyOf(configuredSenders);
    }

    public List<DeliveryResult> broadcast(List<User> users, Notification notification,
                                          List<DeliveryChannel> channels) {
        Objects.requireNonNull(users, "Список пользователей не должен быть null.");
        Objects.requireNonNull(notification, "Уведомление не должно быть null.");
        Objects.requireNonNull(channels, "Список каналов не должен быть null.");

        String message = notification.format();
        List<DeliveryResult> results = new ArrayList<>();
        for (User user : users) {
            Objects.requireNonNull(user, "Пользователь не должен быть null.");
            for (DeliveryChannel channel : channels) {
                Objects.requireNonNull(channel, "Канал не должен быть null.");
                if (!user.hasEnabled(channel)) {
                    results.add(new DeliveryResult(user.getName(), channel,
                            DeliveryStatus.SKIPPED, "", "канал отключён в настройках пользователя"));
                    continue;
                }

                NotificationSender sender = senders.get(channel);
                if (sender == null) {
                    results.add(new DeliveryResult(user.getName(), channel,
                            DeliveryStatus.FAILED, "", "для канала не настроен отправитель"));
                    continue;
                }

                try {
                    String destination = sender.destinationFor(user);
                    results.add(new DeliveryResult(user.getName(), channel,
                            DeliveryStatus.DELIVERED, destination, message));
                } catch (DeliveryException exception) {
                    results.add(new DeliveryResult(user.getName(), channel,
                            DeliveryStatus.FAILED, "", exception.getMessage()));
                }
            }
        }
        return List.copyOf(results);
    }
}
