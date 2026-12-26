import java.util.List;
import java.util.Set;

public final class Main {
    private Main() { }

    public static void main(String[] args) {
        User anna = new User("u-1", "Анна", "anna@example.edu", null,
                Set.of(DeliveryChannel.EMAIL, DeliveryChannel.SMS));
        User boris = new User("u-2", "Борис", null, "+79990001122",
                Set.of(DeliveryChannel.SMS, DeliveryChannel.PUSH));
        List<User> recipients = List.of(anna, boris);

        NotificationService service = new NotificationService(List.of(
                new EmailSender(), new SmsSender(), new PushSender()));

        Notification classroomUpdate = new ClassroomChangeNotification(
                "Расписание", "304");
        Notification deadlineReminder = new DeadlineReminderNotification(
                "Учебный процесс", "Лабораторная № 5", "13 ноября");

        runScenario(service, recipients, classroomUpdate,
                List.of(DeliveryChannel.EMAIL, DeliveryChannel.SMS),
                "Запуск 1: Перенос пары, каналы [Email, SMS]");
        runScenario(service, recipients, deadlineReminder,
                List.of(DeliveryChannel.EMAIL, DeliveryChannel.SMS, DeliveryChannel.PUSH),
                "Запуск 2: Срок сдачи, каналы [Email, SMS, Push]");
    }

    private static void runScenario(NotificationService service, List<User> users,
                                    Notification notification, List<DeliveryChannel> channels,
                                    String scenarioTitle) {
        System.out.println("\n" + scenarioTitle);
        System.out.println("Текст рассылки: " + notification.format());
        for (DeliveryResult result : service.broadcast(users, notification, channels)) {
            printResult(result);
        }
    }

    private static void printResult(DeliveryResult result) {
        String prefix = result.userName() + ", " + result.channel();
        switch (result.status()) {
            case DELIVERED -> System.out.println("[" + result.channel() + " -> "
                    + result.destination() + "] " + result.message() + " — доставлено.");
            case SKIPPED -> System.out.println(prefix + " — Пропущено.");
            case FAILED -> System.out.println(prefix + " — Ошибка доставки: "
                    + result.message() + ".");
        }
    }
}
