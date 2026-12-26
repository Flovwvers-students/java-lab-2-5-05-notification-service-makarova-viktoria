import java.util.List;
import java.util.Set;

public final class NotificationServiceTest {
    private NotificationServiceTest() { }

    public static void main(String[] args) {
        NotificationService service = new NotificationService(List.of(
                new EmailSender(), new SmsSender(), new PushSender()));
        User user = new User("test-1", "Тест", null, "+70000000000",
                Set.of(DeliveryChannel.EMAIL, DeliveryChannel.SMS));
        List<DeliveryResult> results = service.broadcast(
                List.of(user), new ClassroomChangeNotification("Расписание", "101"),
                List.of(DeliveryChannel.EMAIL, DeliveryChannel.SMS, DeliveryChannel.PUSH));

        check(results.size() == 3, "Должно быть три результата доставки.");
        check(results.get(0).status() == DeliveryStatus.FAILED,
                "Email без адреса должен завершиться ошибкой.");
        check(results.get(1).status() == DeliveryStatus.DELIVERED,
                "SMS с номером должен быть доставлен.");
        check(results.get(2).status() == DeliveryStatus.SKIPPED,
                "Отключённый Push должен быть пропущен.");
        System.out.println("Все проверки пройдены.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
