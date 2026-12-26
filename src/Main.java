import java.util.List;
import java.util.Set;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        String annaId = "u-1";
        String annaName = "Анна";
        String annaEmail = "anna@example.edu";
        String annaPhone = null;
        Set<String> annaEnabledChannels = Set.of(EmailChannel.ID, SmsChannel.ID);
        User anna = new User(annaId, annaName, annaEmail, annaPhone, annaEnabledChannels);

        String borisId = "u-2";
        String borisName = "Борис";
        String borisEmail = "boris@example.edu";
        String borisPhone = "+79990001122";
        Set<String> borisEnabledChannels = Set.of(SmsChannel.ID, PushChannel.ID);
        User boris = new User(borisId, borisName, borisEmail, borisPhone,
                borisEnabledChannels);
        List<User> recipients = List.of(anna, boris);

        EmailChannel emailChannel = new EmailChannel();
        SmsChannel smsChannel = new SmsChannel();
        PushChannel pushChannel = new PushChannel();
        NotificationService notificationService = new NotificationService();

        String classroomNotificationTitle = "Расписание";
        String classroomNumber = "304";
        Notification classroomNotification = new ClassroomChangeNotification(
                classroomNotificationTitle, classroomNumber);

        String deadlineNotificationTitle = "Учебный процесс";
        String assignmentName = "Лабораторная № 5";
        String deadlineDate = "13 ноября";
        Notification deadlineNotification = new DeadlineReminderNotification(
                deadlineNotificationTitle, assignmentName, deadlineDate);

        List<NotificationChannel> classroomChannels = List.of(emailChannel, smsChannel);
        List<NotificationChannel> allChannels = List.of(emailChannel, smsChannel, pushChannel);

        runScenario(notificationService, recipients, classroomNotification, classroomChannels,
                "Запуск 1: Перенос пары, каналы [Email, SMS]");
        runScenario(notificationService, recipients, deadlineNotification, allChannels,
                "Запуск 2: Срок сдачи, каналы [Email, SMS, Push]");
    }

    private static void runScenario(NotificationService notificationService, List<User> recipients,
                                    Notification notification, List<NotificationChannel> channels,
                                    String scenarioTitle) {
        System.out.println("\n" + scenarioTitle);
        notificationService.broadcast(recipients, notification, channels);
    }
}
