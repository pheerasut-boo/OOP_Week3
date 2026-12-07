public class Student extends User {
    public Student(String id, String name) {
        super(id, name);
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String getDashboardTitle() {
        return "Student Dashboard";
    }

    @Override
    public String getPermission() {
        return "READ_COURSE & VIEW_GRADE";
    }
}