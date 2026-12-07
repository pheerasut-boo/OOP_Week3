import javax.swing.JOptionPane; // เพิ่ม import ด้านบนสุดใต้บรรทัด package

public class LoginFrame extends javax.swing.JFrame {

    public LoginFrame() {
        initComponents();
        setLocationRelativeTo(null); // จัดหน้าต่างให้อยู่กึ่งกลางหน้าจอ
    }

    // ... ส่วนของ initComponents() ที่ NetBeans สร้างให้ (ห้ามแก้ไข) ...

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String role = cbRole.getSelectedItem().toString();

        // ตรวจสอบว่ากรอกข้อมูลครบหรือไม่
        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "กรุณากรอกรหัสและชื่อให้ครบถ้วน / Please enter ID and Name.");
            return;
        }

        // Polymorphism: ใช้ตัวแปรชนิดคลาสแม่ (User) อ้างอิงถึงอ็อบเจกต์คลาสลูก
        User user;
        if (role.equals("Student")) {
            user = new Student(id, name);
            lblPreview.setText(user.welcomeMessage());
            new StudentFrame(user).setVisible(true);
        } else if (role.equals("Teacher")) {
            user = new Teacher(id, name);
            lblPreview.setText(user.welcomeMessage());
            new TeacherFrame(user).setVisible(true);
        } else {
            user = new Admin(id, name);
            lblPreview.setText(user.welcomeMessage());
            new AdminFrame(user).setVisible(true);
        }

        this.dispose(); // ปิดหน้าต่าง LoginFrame ปัจจุบัน
    }                                       

    // ... ส่วนของ main() และประกาศตัวแปร Components ด้านล่างที่ NetBeans สร้างให้ ...
}