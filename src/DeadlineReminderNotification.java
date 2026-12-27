public final class DeadlineReminderNotification extends Notification {
    private final String assignmentName;
    private final String deadlineDate;

    public DeadlineReminderNotification(String title, String assignmentName, String deadlineDate) {
        super(title);

        if (assignmentName == null || assignmentName.isBlank()) {
            throw new IllegalArgumentException("Название работы не должно быть пустым.");
        }

        if (deadlineDate == null || deadlineDate.isBlank()) {
            throw new IllegalArgumentException("Дата сдачи не должна быть пустой.");
        }

        this.assignmentName = assignmentName;
        this.deadlineDate = deadlineDate;
    }

    @Override
    protected String formatBody() {
        return "Срок сдачи работы «" + assignmentName + "» — " + deadlineDate;
    }
}
