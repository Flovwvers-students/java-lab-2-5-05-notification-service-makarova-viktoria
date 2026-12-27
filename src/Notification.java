public abstract class Notification {
    private final String title;

    protected Notification(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Заголовок уведомления не должен быть пустым.");
        }

        this.title = title;
    }

    public final String getTitle() {
        return title;
    }

    public final String format() {
        return title + ": " + formatBody();
    }

    protected abstract String formatBody();
}
