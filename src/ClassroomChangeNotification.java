public final class ClassroomChangeNotification extends Notification {
    private final String classroom;

    public ClassroomChangeNotification(String title, String classroom) {
        super(title);

        if (classroom == null || classroom.isBlank()) {
            throw new IllegalArgumentException("Номер аудитории не должен быть пустым.");
        }

        this.classroom = classroom;
    }

    @Override
    protected String formatBody() {
        return "Пара перенесена в аудиторию " + classroom;
    }
}
