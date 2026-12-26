import java.util.Set;

public final class User {
    private final String id;
    private final String name;
    private final String email;
    private final String phone;
    private final Set<String> enabledChannels;

    public User(String id, String name, String email, String phone, Set<String> enabledChannels) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Идентификатор пользователя не должен быть пустым.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя пользователя не должно быть пустым.");
        }

        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.enabledChannels = enabledChannels == null ? Set.of() : Set.copyOf(enabledChannels);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isNotificationEnabled(String channelId) {
        return enabledChannels.contains(channelId);
    }
}
