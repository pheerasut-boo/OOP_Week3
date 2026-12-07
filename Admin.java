public class Admin extends User {
    public Admin(String id, String name) {
        super(id, name);
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public String getDashboardTitle() {
        return "Administrator Control Panel";
    }

    @Override
    public String getPermission() {
        return "FULL_SYSTEM_ACCESS";
    }
}