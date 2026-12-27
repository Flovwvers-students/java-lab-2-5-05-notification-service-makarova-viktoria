import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;

public final class NotificationServiceTest {
    private static final String EXPECTED_ADDRESS_FORMAT = "[%s -> %s]";

    private NotificationServiceTest() {
    }

    public static void main(String[] args) {
        String annaId = "u-1";
        String annaName = "Анна";
        String annaEmail = "anna@example.edu";
        String annaPhone = null;
        Set<String> annaChannels = Set.of(EmailChannel.ID, SmsChannel.ID);
        User anna = new User(annaId, annaName, annaEmail, annaPhone, annaChannels);

        String borisId = "u-2";
        String borisName = "Борис";
        String borisEmail = "boris@example.edu";
        String borisPhone = "+79990001122";
        Set<String> borisChannels = Set.of(SmsChannel.ID, PushChannel.ID);
        User boris = new User(borisId, borisName, borisEmail, borisPhone, borisChannels);
        List<User> users = List.of(anna, boris);

        String notificationTitle = "Расписание";
        String classroomNumber = "304";
        Notification notification = new ClassroomChangeNotification(
                notificationTitle, classroomNumber);
        List<NotificationChannel> channels = List.of(
                new EmailChannel(), new SmsChannel(), new PushChannel());
        NotificationService service = new NotificationService();

        String actualOutput = captureBroadcastOutput(service, users, notification, channels);
        checkBroadcastResults(actualOutput, annaEmail, borisEmail, borisPhone);
        checkBlankContactsAreRejected(service);
        checkNotificationValidation();
        System.out.println("Все проверки пройдены.");
    }

    private static String captureBroadcastOutput(NotificationService service, List<User> users,
                                                  Notification notification,
                                                  List<NotificationChannel> channels) {
        ByteArrayOutputStream capturedBytes = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;
        PrintStream capturedOutput = new PrintStream(capturedBytes, true, StandardCharsets.UTF_8);

        try {
            System.setOut(capturedOutput);
            service.broadcast(users, notification, channels);
        } finally {
            System.setOut(originalOutput);
            capturedOutput.close();
        }

        return capturedBytes.toString(StandardCharsets.UTF_8);
    }

    private static void checkBroadcastResults(String output, String annaEmail,
                                              String borisEmail, String borisPhone) {
        check(output.contains(formatExpectedAddress(EmailChannel.ID, annaEmail)),
                "Email-канал должен сохранять адрес получателя в выводе.");
        check(output.contains("Анна, Email — доставлено."),
                "Успешная отправка Email должна содержать имя пользователя.");
        check(output.contains("Анна, SMS — Ошибка доставки: отсутствует номер телефона."),
                "Отсутствующий номер должен давать ошибку SMS.");
        check(output.contains("Борис, EMAIL — Пропущено."),
                "Отключённый Email должен быть пропущен.");
        check(!output.contains(formatExpectedAddress(EmailChannel.ID, borisEmail)),
                "Email не должен отправляться пользователю с отключённым каналом.");
        check(output.contains(formatExpectedAddress(SmsChannel.ID, borisPhone)),
                "SMS-канал должен сохранять номер получателя в выводе.");
        check(output.contains("Борис, SMS — доставлено."),
                "Успешная отправка SMS должна содержать имя пользователя.");
        check(output.contains("Борис, Push — доставлено."),
                "Успешная отправка Push должна содержать имя пользователя.");
    }

    private static String formatExpectedAddress(String channelId, String destination) {
        return String.format(EXPECTED_ADDRESS_FORMAT, channelId, destination);
    }

    private static void checkBlankContactsAreRejected(NotificationService service) {
        String userId = "test-1";
        String userName = "Тест";
        String blankEmail = " ";
        String blankPhone = "";
        Set<String> enabledChannels = Set.of(EmailChannel.ID, SmsChannel.ID);
        User user = new User(userId, userName, blankEmail, blankPhone, enabledChannels);
        String testNotificationTitle = "Проверка";
        String testClassroomNumber = "101";
        Notification testNotification = new ClassroomChangeNotification(
                testNotificationTitle, testClassroomNumber);
        List<User> testUsers = List.of(user);
        List<NotificationChannel> testChannels = List.of(new EmailChannel(), new SmsChannel());

        String output = captureBroadcastOutput(service, testUsers, testNotification, testChannels);
        check(output.contains("Тест, EMAIL — Ошибка доставки: отсутствует адрес электронной почты."),
                "Пробельный Email должен считаться отсутствующим.");
        check(output.contains("Тест, SMS — Ошибка доставки: отсутствует номер телефона."),
                "Пустой телефон должен считаться отсутствующим.");
    }

    private static void checkNotificationValidation() {
        boolean rejectedBlankTitle = false;
        String blankTitle = " ";
        String validClassroomNumber = "101";

        try {
            new ClassroomChangeNotification(blankTitle, validClassroomNumber);
        } catch (IllegalArgumentException exception) {
            rejectedBlankTitle = true;
        }

        check(rejectedBlankTitle, "Пустой заголовок уведомления должен отклоняться.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
