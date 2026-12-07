import javax.swing.JOptionPane;

public class LoginFrame extends javax.swing.JFrame {

    private javax.swing.JButton btnNext;
    private javax.swing.JComboBox<String> cbRole;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lblPreview;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtName;

    public LoginFrame() {
        initComponents();
        setLocationRelativeTo(null); // จัดหน้าต่างกึ่งกลางจอ
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cbRole = new javax.swing.JComboBox<>();
        btnNext = new javax.swing.JButton();
        lblPreview = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("System Login - Week 3");

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 20));
        jLabel1.setText("System Login");

        jLabel2.setText("User ID:");
        jLabel3.setText("Full Name:");
        jLabel4.setText("Role:");

        cbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Student", "Teacher", "Admin" }));

        btnNext.setText("Next ->");
        btnNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextActionPerformed(evt);
            }
        });

        lblPreview.setText("Status: Ready");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(txtId)
                    .addComponent(jLabel3)
                    .addComponent(txtName)
                    .addComponent(jLabel4)
                    .addComponent(cbRole, 0, 280, Short.MAX_VALUE)
                    .addComponent(btnNext, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPreview, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbRole, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnNext, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblPreview)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String role = cbRole.getSelectedItem().toString();

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "กรุณากรอกรหัสและชื่อให้ครบถ้วน / Please enter ID and Name.");
            return;
        }

        // Polymorphism: ใช้ตัวแปรอ้างอิงชนิด User (คลาสแม่)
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

        this.dispose(); // ปิดหน้า LoginFrame
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}