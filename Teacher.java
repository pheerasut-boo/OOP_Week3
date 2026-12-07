public class Teacher extends User {
    public Teacher(String id, String name) {
        super(id, name);
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    @Override
    public String getDashboardTitle() {
        return "Teacher Dashboard";
    }

    @Override
    public String getPermission() {
        return "MANAGE_COURSE & EDIT_GRADE";
    }
}