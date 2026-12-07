public abstract class User {
    protected String id;
    protected String name;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getDisplayName() {
        return id + " - " + name;
    }

    // Abstract methods บังคับให้คลาสลูก Override
    public abstract String getRole();
    public abstract String getDashboardTitle();
    public abstract String getPermission();

    // Polymorphic method เรียกใช้เมธอดของคลาสลูกจริงขณะรัน (Dynamic Binding)
    public String welcomeMessage() {
        return "Welcome " + getRole() + " : " + getDisplayName() + " [" + getPermission() + "]";
    }
}